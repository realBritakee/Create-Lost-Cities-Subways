package net.britakeestudio.createcities.autoloader;

import com.mojang.logging.LogUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import org.slf4j.Logger;

import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/** Turns the slope track of mirrored Lost Cities ramps to face the right way (see {@link TrackShapeFix}). */
public class TrackMirrorListener {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final ResourceLocation TRACK_ID = ResourceLocation.parse("create:track");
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
        for (LevelChunkSection section : chunk.getSections()) {
            if (section.maybeHas(state -> state.getBlock() == track.get())) {
                pending.add(new PendingChunk(level, chunk.getPos(), 0));
                return;
            }
        }
    }

    @SubscribeEvent
    public void onServerTick(ServerTickEvent.Post event) {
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
                fixChunk(next.level(), chunk, track.get());
            } catch (RuntimeException e) {
                LOGGER.warn("CreateCities: could not check track shapes in chunk {}", next.pos(), e);
            }
        }
    }

    private static void fixChunk(ServerLevel level, LevelChunk chunk, Block track) {
        LevelChunkSection[] sections = chunk.getSections();
        int fixed = 0;
        for (int i = 0; i < sections.length; i++) {
            if (!sections[i].maybeHas(state -> state.getBlock() == track)) {
                continue;
            }
            int minY = chunk.getMinBuildHeight() + i * 16;
            for (int y = minY; y < minY + 16; y++) {
                for (int z = 0; z < 16; z++) {
                    for (int x = 0; x < 16; x++) {
                        BlockPos pos = new BlockPos(chunk.getPos().getMinBlockX() + x, y, chunk.getPos().getMinBlockZ() + z);
                        fixed += fixBlock(level, chunk, track, pos) ? 1 : 0;
                    }
                }
            }
        }
        if (fixed > 0) {
            LOGGER.info("CreateCities: turned {} mirrored slope track blocks in chunk {}", fixed, chunk.getPos());
        }
    }

    private static boolean fixBlock(ServerLevel level, LevelChunk chunk, Block track, BlockPos pos) {
        BlockState state = chunk.getBlockState(pos);
        if (state.getBlock() != track) {
            return false;
        }
        String shape = shapeName(state);
        if (!TrackShapeFix.ASCENDING_EAST.equals(shape) && !TrackShapeFix.ASCENDING_WEST.equals(shape)) {
            return false;
        }
        // Only look inside this chunk: block lookups outside it would wrap around.
        int localX = pos.getX() & 15;
        boolean east = localX < 15 && chunk.getBlockState(pos.east().above()).getBlock() == track;
        boolean west = localX > 0 && chunk.getBlockState(pos.west().above()).getBlock() == track;
        String corrected = TrackShapeFix.correctedShape(shape, east, west);
        if (corrected.equals(shape)) {
            return false;
        }
        BlockState updated = withShape(state, corrected);
        if (updated == state) {
            return false;
        }
        level.setBlock(pos, updated, Block.UPDATE_CLIENTS);
        return true;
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
