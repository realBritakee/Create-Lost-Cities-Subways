package net.britakeestudio.createcities.autoloader;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.event.entity.player.PlayerEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * Manages custom player spawning and dimension configuration.
 *
 * Adapted for 1.19.2: uses Registry.DIMENSION_REGISTRY (available up through 1.19.x).
 * In 1.20+ this became net.minecraft.core.registries.Registries.DIMENSION.
 */
@EventBusSubscriber(modid = LostCitiesAutoloaderMod.MODID)
public class DimensionManager {
    private static final Logger LOGGER = LogManager.getLogger();

    /**
     * Apply dimension configuration to Lost Cities
     */
    public static void applyDimensionConfiguration() {
        try {
            boolean enableCustomSpawn = AutoloaderConfigSimple.ENABLE_CUSTOM_SPAWN.get();
            String playerSpawnDimension = AutoloaderConfigSimple.PLAYER_SPAWN_DIMENSION.get();
            String lostCityDimension = AutoloaderConfigSimple.LOST_CITY_DIMENSION.get();

            LOGGER.info("Applying dimension configuration:");
            LOGGER.info("  Custom spawn enabled: {}", enableCustomSpawn);
            LOGGER.info("  Player spawn dimension: {}", playerSpawnDimension);
            LOGGER.info("  Lost city dimension: {}", lostCityDimension);

            updateLostCitiesDimensionConfig(lostCityDimension);

        } catch (Exception e) {
            LOGGER.error("Failed to apply dimension configuration", e);
        }
    }

    /**
     * Update Lost Cities configuration to generate in the specified dimension
     */
    private static void updateLostCitiesDimensionConfig(String targetDimension) {
        try {
            Path configPath = Paths.get("config/lostcities/common.toml");

            if (!Files.exists(configPath)) {
                LOGGER.warn("Lost Cities config file not found at: {}", configPath);
                return;
            }

            List<String> lines = Files.readAllLines(configPath);
            boolean updated = false;

            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i);
                if (line.trim().startsWith("dimensionsWithProfiles")) {
                    String newLine = "\tdimensionsWithProfiles = [\"" + targetDimension + "=default\"]";
                    lines.set(i, newLine);
                    updated = true;
                    LOGGER.info("Updated Lost Cities dimension configuration to: {}", targetDimension);
                    break;
                }
            }

            if (updated) {
                Files.write(configPath, lines);
                LOGGER.info("Lost Cities configuration file updated successfully");
            } else {
                LOGGER.warn("Could not find dimensionsWithProfiles setting in Lost Cities config");
            }

        } catch (IOException e) {
            LOGGER.error("Failed to update Lost Cities dimension configuration", e);
        }
    }

    /**
     * Handle player login to potentially teleport to custom spawn dimension.
     *
     * Note: In 1.19.2 ResourceKey.create() uses Registry.DIMENSION_REGISTRY
     * instead of 1.20's net.minecraft.core.registries.Registries.DIMENSION.
     */
    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        try {
            boolean enableCustomSpawn = AutoloaderConfigSimple.ENABLE_CUSTOM_SPAWN.get();

            if (!enableCustomSpawn) {
                LOGGER.debug("Custom spawn disabled, player will spawn in default dimension");
                return;
            }

            String playerSpawnDimension = AutoloaderConfigSimple.PLAYER_SPAWN_DIMENSION.get();
            String playerSpawnCoordinates = AutoloaderConfigSimple.PLAYER_SPAWN_COORDINATES.get();
            String playerSpawnFacing = AutoloaderConfigSimple.PLAYER_SPAWN_FACING.get();

            LOGGER.info("Custom spawn enabled - target dimension: {}, coordinates: '{}', facing: '{}'",
                       playerSpawnDimension, playerSpawnCoordinates, playerSpawnFacing);

            if (event.getEntity() instanceof ServerPlayer serverPlayer) {
                teleportPlayerToDimension(serverPlayer, playerSpawnDimension, playerSpawnCoordinates, playerSpawnFacing);
            }

        } catch (Exception e) {
            LOGGER.error("Failed to handle custom player spawn", e);
        }
    }

    /**
     * Teleport a player to the specified dimension with custom coordinates and facing.
     */
    @SuppressWarnings("deprecation")
    private static void teleportPlayerToDimension(ServerPlayer player, String dimensionName,
                                                   String coordinates, String facing) {
        try {
            ResourceLocation dimensionLocation = new ResourceLocation(dimensionName);
            // 1.19.2 uses Registry.DIMENSION_REGISTRY (1.20+ uses Registries.DIMENSION)
            ResourceKey<Level> dimensionKey = ResourceKey.create(Registry.DIMENSION_REGISTRY, dimensionLocation);

            ServerLevel targetLevel = player.getServer().getLevel(dimensionKey);

            if (targetLevel == null) {
                LOGGER.error("Target dimension does not exist: {}", dimensionName);
                return;
            }

            double x, y, z;
            boolean useCustomCoordinates = false;

            if (coordinates != null && !coordinates.trim().isEmpty()) {
                try {
                    String[] parts = coordinates.split(",");
                    if (parts.length != 3) {
                        throw new IllegalArgumentException("Coordinates must be in format 'x,y,z'");
                    }
                    x = Double.parseDouble(parts[0].trim());
                    y = Double.parseDouble(parts[1].trim());
                    z = Double.parseDouble(parts[2].trim());
                    useCustomCoordinates = true;
                    LOGGER.debug("Using custom coordinates: ({}, {}, {})", x, y, z);
                } catch (Exception e) {
                    LOGGER.warn("Invalid coordinates format '{}', using default spawn", coordinates);
                    x = targetLevel.getSharedSpawnPos().getX();
                    y = targetLevel.getSharedSpawnPos().getY();
                    z = targetLevel.getSharedSpawnPos().getZ();
                }
            } else {
                LOGGER.debug("No custom coordinates specified, using default spawn");
                x = targetLevel.getSharedSpawnPos().getX();
                y = targetLevel.getSharedSpawnPos().getY();
                z = targetLevel.getSharedSpawnPos().getZ();
            }

            float yRot = player.getYRot();
            boolean useCustomFacing = false;

            if (facing != null && !facing.trim().isEmpty()) {
                try {
                    double facingDegrees = Double.parseDouble(facing.trim());
                    yRot = (float) (facingDegrees - 180.0f);
                    if (yRot < 0) yRot += 360;
                    useCustomFacing = true;
                    LOGGER.debug("Using custom facing: {} degrees", facingDegrees);
                } catch (Exception e) {
                    LOGGER.warn("Invalid facing format '{}', using default facing", facing);
                }
            }

            if (player.getLevel().dimension().equals(dimensionKey) && useCustomCoordinates &&
                Math.abs(player.getX() - x) < 1.0 &&
                Math.abs(player.getY() - y) < 1.0 &&
                Math.abs(player.getZ() - z) < 1.0) {
                LOGGER.debug("Player is already at target location in dimension: {}", dimensionName);
                return;
            }

            String locationDesc = useCustomCoordinates ?
                String.format("at coordinates (%.1f, %.1f, %.1f)", x, y, z) :
                "at default spawn";
            String facingDesc = useCustomFacing ?
                String.format("facing %.1f degrees", Double.parseDouble(facing)) :
                "with default facing";

            LOGGER.info("Teleporting player {} to dimension: {} {} {}",
                       player.getName().getString(), dimensionName, locationDesc, facingDesc);

            player.teleportTo(targetLevel, x, y, z, yRot, 0.0f);

            LOGGER.info("Successfully teleported player to {}", dimensionName);

        } catch (Exception e) {
            LOGGER.error("Failed to teleport player to dimension: {}", dimensionName, e);
        }
    }

    public static String getLostCityDimensionConfiguration() {
        return AutoloaderConfigSimple.LOST_CITY_DIMENSION.get();
    }

    public static String getPlayerSpawnDimensionConfiguration() {
        return AutoloaderConfigSimple.PLAYER_SPAWN_DIMENSION.get();
    }

    public static boolean isCustomSpawnEnabled() {
        return AutoloaderConfigSimple.ENABLE_CUSTOM_SPAWN.get();
    }
}
