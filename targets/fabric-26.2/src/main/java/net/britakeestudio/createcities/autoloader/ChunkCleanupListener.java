package net.britakeestudio.createcities.autoloader;

import com.mojang.logging.LogUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import org.slf4j.Logger;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ChunkCleanupListener {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static Field pendingBlockEntitiesField = null;

    static {
        try {
            pendingBlockEntitiesField = LevelChunk.class.getDeclaredField("pendingBlockEntities");
            pendingBlockEntitiesField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            LOGGER.error("CreateCities: Failed to find pendingBlockEntities field for chunk cleanup. Ghost block entities may cause log spam.");
        }
    }

    public void register() {
        ServerChunkEvents.CHUNK_LOAD.register((level, chunk, generated) -> onChunkLoad(chunk));
    }

    private void onChunkLoad(LevelChunk chunk) {
        if (pendingBlockEntitiesField != null) {
            try {
                @SuppressWarnings("unchecked")
                Map<BlockPos, CompoundTag> pending = (Map<BlockPos, CompoundTag>) pendingBlockEntitiesField.get(chunk);
                
                if (pending != null && !pending.isEmpty()) {
                    List<BlockPos> toRemove = new ArrayList<>();
                    for (BlockPos pos : pending.keySet()) {
                        BlockState state = chunk.getBlockState(pos);
                        // If the block at this position does not expect a BlockEntity, the pending NBT is a ghost!
                        // This happens when LostCities carves out buildings using structure_void but forgets to clear NBT.
                        if (!state.hasBlockEntity()) {
                            toRemove.add(pos);
                        }
                    }
                    
                    if (!toRemove.isEmpty()) {
                        for (BlockPos pos : toRemove) {
                            pending.remove(pos);
                            chunk.removeBlockEntity(pos);
                        }
                        LOGGER.debug("CreateCities: Cleaned up {} ghost block entities in chunk {}", toRemove.size(), chunk.getPos());
                    }
                }
            } catch (Exception e) {
                // Silently ignore reflection access exceptions during gameplay to avoid lag
            }
        }
    }
}
