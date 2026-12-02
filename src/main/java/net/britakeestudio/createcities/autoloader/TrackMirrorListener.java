package net.britakeestudio.createcities.autoloader;

import com.mojang.logging.LogUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import org.slf4j.Logger;

import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/** Turns the slope track of mirrored Lost Cities ramps to face the right way (see {@link TrackShapeFix}). */
public class TrackMirrorListener {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final ResourceLocation TRACK_ID = new ResourceLocation("create", "track");
    private static final String SHAPE = "shape";
    private static final int MAX_CHUNKS_PER_TICK = 4;
    private static final int MAX_TRIES = 200;

    /** Chunks waiting for the fix. Changing blocks during chunk loading makes Create wait for chunks that are still loading. */
    private final Queue<PendingChunk> pending = new ConcurrentLinkedQueue<>();

    private record PendingChunk(ServerLevel level, ChunkPos pos, int tries) {
    }

    @SubscribeEvent
    public void onChunkLoad(ChunkEvent.Load event) {
        if (!(event.getChunk() instanceof LevelChunk chunk) || !(chunk.getLevel() instanceof ServerLevel level)) {
            return;
        }
        Optional<Block> track = BuiltInRegistries.BLOCK.getOptional(TRACK_ID);
        if (track.isEmpty()) {
            return;
        }
        if (hasTrack(chunk, track.get())) {
            pending.add(new PendingChunk(level, chunk.getPos(), 0));
        }
        // A neighbour that loads later may be the water the ramp has to be sealed against.
        for (int dx = -1; dx <= 1; dx += 2) {
            LevelChunk neighbor = level.getChunkSource().getChunkNow(chunk.getPos().x + dx, chunk.getPos().z);
            if (neighbor != null && hasTrack(neighbor, track.get())) {
                pending.add(new PendingChunk(level, neighbor.getPos(), 0));
            }
        }
    }

    private static boolean hasTrack(LevelChunk chunk, Block track) {
        for (LevelChunkSection section : chunk.getSections()) {
            if (section.maybeHas(state -> state.getBlock() == track)) {
                return true;
            }
        }
        return false;
    }

    @SubscribeEvent
    public void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Optional<Block> track = BuiltInRegistries.BLOCK.getOptional(TRACK_ID);
        for (int i = 0; i < MAX_CHUNKS_PER_TICK && track.isPresent(); i++) {
            PendingChunk next = pending.poll();
            if (next == null) {
                return;
            }
            LevelChunk chunk = next.level().getChunkSource().getChunkNow(next.pos().x, next.pos().z);
            if (chunk == null) {
                if (next.tries() < MAX_TRIES) {
                    pending.add(new PendingChunk(next.level(), next.pos(), next.tries() + 1));
                }
                continue;
            }
            try {
                int slopes = fixChunk(next.level(), chunk, track.get());
                boolean sealed = slopes == 0 || sealSeams(next.level(), chunk);
                if (!sealed && next.tries() < MAX_TRIES) {
                    pending.add(new PendingChunk(next.level(), next.pos(), next.tries() + 1));
                }
            } catch (RuntimeException e) {
                LOGGER.warn("CreateCities: could not check track shapes in chunk {}", next.pos(), e);
            }
        }
    }

    /** Turns mirrored slope track. Returns how many slope track blocks the chunk holds (0 = not a ramp). */
    private static int fixChunk(ServerLevel level, LevelChunk chunk, Block track) {
        LevelChunkSection[] sections = chunk.getSections();
        int slopes = 0;
        int turned = 0;
        for (int i = 0; i < sections.length; i++) {
            if (!sections[i].maybeHas(state -> state.getBlock() == track)) {
                continue;
            }
            int minY = chunk.getMinBuildHeight() + i * 16;
            for (int y = minY; y < minY + 16; y++) {
                for (int z = 0; z < 16; z++) {
                    for (int x = 0; x < 16; x++) {
                        BlockPos pos = new BlockPos(chunk.getPos().getMinBlockX() + x, y, chunk.getPos().getMinBlockZ() + z);
                        int result = fixBlock(level, chunk, track, pos);
                        slopes += result >= 0 ? 1 : 0;
                        turned += result == 1 ? 1 : 0;
                    }
                }
            }
        }
        if (turned > 0) {
            LOGGER.info("CreateCities: turned {} mirrored slope track blocks in chunk {}", turned, chunk.getPos());
        }
        return slopes;
    }

    /**
     * Fills the open tunnel cells (cave_air) along the west and east chunk edge with quartz where the
     * neighbouring chunk has water, so a flooded neighbour cannot pour into the ramp.
     *
     * @return false when a neighbour chunk is not loaded yet and the check has to be repeated
     */
    private static boolean sealSeams(ServerLevel level, LevelChunk chunk) {
        boolean complete = true;
        int sealed = 0;
        for (int dx = -1; dx <= 1; dx += 2) {
            LevelChunk neighbor = level.getChunkSource().getChunkNow(chunk.getPos().x + dx, chunk.getPos().z);
            if (neighbor == null) {
                complete = false;
                continue;
            }
            int localX = dx < 0 ? 0 : 15;
            for (int y = chunk.getMinBuildHeight(); y < chunk.getMaxBuildHeight(); y++) {
                for (int z = 0; z < 16; z++) {
                    BlockPos pos = new BlockPos(chunk.getPos().getMinBlockX() + localX, y, chunk.getPos().getMinBlockZ() + z);
                    if (chunk.getBlockState(pos).getBlock() != Blocks.CAVE_AIR
                            || !neighbor.getFluidState(pos.offset(dx, 0, 0)).is(FluidTags.WATER)) {
                        continue;
                    }
                    level.setBlock(pos, Blocks.QUARTZ_BLOCK.defaultBlockState(), Block.UPDATE_CLIENTS);
                    sealed++;
                }
            }
        }
        if (sealed > 0) {
            LOGGER.info("CreateCities: sealed {} tunnel cells against water in chunk {}", sealed, chunk.getPos());
        }
        return complete;
    }

    /** -1 = not a slope track, 0 = slope track already right, 1 = slope track turned. */
    private static int fixBlock(ServerLevel level, LevelChunk chunk, Block track, BlockPos pos) {
        BlockState state = chunk.getBlockState(pos);
        if (state.getBlock() != track) {
            return -1;
        }
        String shape = shapeName(state);
        if (!TrackShapeFix.ASCENDING_EAST.equals(shape) && !TrackShapeFix.ASCENDING_WEST.equals(shape)) {
            return -1;
        }
        // Only look inside this chunk: block lookups outside it would wrap around.
        int localX = pos.getX() & 15;
        boolean east = localX < 15 && chunk.getBlockState(pos.east().above()).getBlock() == track;
        boolean west = localX > 0 && chunk.getBlockState(pos.west().above()).getBlock() == track;
        String corrected = TrackShapeFix.correctedShape(shape, east, west);
        BlockState updated = corrected.equals(shape) ? state : withShape(state, corrected);
        if (updated == state) {
            return 0;
        }
        level.setBlock(pos, updated, Block.UPDATE_CLIENTS);
        return 1;
    }

    private static String shapeName(BlockState state) {
        for (Property<?> property : state.getProperties()) {
            if (SHAPE.equals(property.getName())) {
                return nameOf(state, property);
            }
        }
        return "";
    }

    private static <T extends Comparable<T>> String nameOf(BlockState state, Property<T> property) {
        return property.getName(state.getValue(property));
    }

    private static BlockState withShape(BlockState state, String shape) {
        for (Property<?> property : state.getProperties()) {
            if (SHAPE.equals(property.getName())) {
                return setByName(state, property, shape);
            }
        }
        return state;
    }

    private static <T extends Comparable<T>> BlockState setByName(BlockState state, Property<T> property, String name) {
        return property.getValue(name).map(value -> state.setValue(property, value)).orElse(state);
    }
}
