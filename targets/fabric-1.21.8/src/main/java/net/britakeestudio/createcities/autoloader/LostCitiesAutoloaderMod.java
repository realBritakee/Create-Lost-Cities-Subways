package net.britakeestudio.createcities.autoloader;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

// Entry point "main" in fabric.mod.json
public class LostCitiesAutoloaderMod implements ModInitializer {
    public static final String MODID = "create_cities_subways";
    private static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        LOGGER.info("Lost Cities Autoloader: Initializing mod");

        AutoloaderConfigSimple.load();
        setupConfigDirectory();

        new ChunkCleanupListener().register();
        new TrackMirrorListener().register();
        DimensionManager.register();

        // This is the optimal time to apply Lost Cities configuration: before world generation begins.
        ServerLifecycleEvents.SERVER_STARTING.register(server -> {
            LOGGER.info("Lost Cities Autoloader - Server Starting");
            AutoloaderProfileManager.loadAndApplyConfiguration();
        });
        // Also when each level loads, so newly created worlds are covered.
        ServerWorldEvents.LOAD.register((server, level) -> {
            LOGGER.debug("Level loaded: {}", level);
            AutoloaderProfileManager.loadAndApplyConfiguration();
        });

        registerBuiltinPacks();
        LOGGER.info("Lost Cities Autoloader: Mod initialization complete");
    }

    private void setupConfigDirectory() {
        try {
            Path configDir = Paths.get("config", "create_cities_subways");
            if (!Files.exists(configDir)) {
                Files.createDirectories(configDir);
                LOGGER.info("Created Lost Cities Autoloader configuration directory: {}", configDir);
                
                // Create example configuration file
                createExampleConfig(configDir);
            }
        } catch (IOException e) {
            LOGGER.error("Failed to create configuration directory", e);
        }
    }

    private void createExampleConfig(Path configDir) {
        try {
            Path exampleFile = configDir.resolve("example_preset.json");
            if (!Files.exists(exampleFile)) {
                String exampleContent = """
                    {
                        "profile": "default",
                        "description": "Default Lost Cities profile - cities are generated normally",
                        "settings": {
                            "cityChance": 0.02,
                            "cityMinRadius": 128,
                            "cityMaxRadius": 128,
                            "generateLighting": true,
                            "generateSpawners": false,
                            "ruinChance": 0.1
                        }
                    }
                    """;
                Files.writeString(exampleFile, exampleContent);
                LOGGER.info("Created example configuration: {}", exampleFile);
            }
            
            // Create an example for custom dimensions
            Path dimensionExampleFile = configDir.resolve("custom_dimension_example.json");
            if (!Files.exists(dimensionExampleFile)) {
                String dimensionExampleContent = """
                    {
                        "profile": "tallbuildings",
                        "description": "Example configuration for custom dimensions - requires manual dimension config",
                        "settings": {
                            "cityChance": 0.1,
                            "cityMinRadius": 200,
                            "cityMaxRadius": 200,
                            "generateLighting": true,
                            "generateSpawners": true,
                            "ruinChance": 0.05,
                            "vineChance": 0.2
                        }
                    }
                    """;
                Files.writeString(dimensionExampleFile, dimensionExampleContent);
                LOGGER.info("Created custom dimension example configuration: {}", dimensionExampleFile);
            }
        } catch (IOException e) {
            LOGGER.error("Failed to create example configuration", e);
        }
    }

    /** The packs sit in resourcepacks/<name> inside the jar; Fabric finds them by the id path. */
    private void registerBuiltinPacks() {
        ModContainer self = FabricLoader.getInstance().getModContainer(MODID).orElseThrow();
        ResourceManagerHelper.registerBuiltinResourcePack(ResourceLocation.fromNamespaceAndPath(MODID, "subways_core"), self,
                Component.literal("CreateCities Subways Core Overrides"), ResourcePackActivationType.ALWAYS_ENABLED);
        LOGGER.info("Lost Cities Autoloader: Registered subways_core built-in datapack");

        // Only register the LCMT compatibility pack if LCMT is actually present.
        // LCMT is a pure datapack (no mod ID), so we detect it by scanning the mods directory.
        if (isLcmtPresent()) {
            ResourceManagerHelper.registerBuiltinResourcePack(ResourceLocation.fromNamespaceAndPath(MODID, "lcmt_compat"), self,
                    Component.literal("CreateCities LCMT Compatibility"), ResourcePackActivationType.ALWAYS_ENABLED);
            LOGGER.info("Lost Cities Autoloader: LCMT detected - registered LCMT compatibility datapack");
        } else {
            LOGGER.info("Lost Cities Autoloader: LCMT not detected - skipping LCMT compatibility datapack");
        }
    }

    /**
     * Detects whether the Lost Cities Modern Tweaks (LCMT) datapack is present.
     * LCMT is a pure datapack (not a NeoForge mod), so we cannot use ModList.get().isLoaded().
     * Instead, we scan the mods directory and the global datapacks directory for files
     * whose names match known LCMT distribution patterns.
     */
    private boolean isLcmtPresent() {
        // First check if loaded as a NeoForge mod (e.g. mod ID 'lcmt' or 'lostcities_modern_tweaks')
        FabricLoader loader = FabricLoader.getInstance();
        if (loader.isModLoaded("lcmt") || loader.isModLoaded("lostcities_modern_tweaks")) {
            LOGGER.debug("Found LCMT via mod list");
            return true;
        }

        // Check the mods directory for LCMT jar/zip files or folders
        Path modsDir = loader.getGameDir().resolve("mods");
        if (scanDirectoryForLcmt(modsDir)) {
            LOGGER.debug("Found LCMT in mods directory: {}", modsDir);
            return true;
        }

        // Check the global datapacks directory
        Path globalDatapacks = loader.getGameDir().resolve("datapacks");
        if (scanDirectoryForLcmt(globalDatapacks)) {
            LOGGER.debug("Found LCMT in global datapacks directory: {}", globalDatapacks);
            return true;
        }

        return false;
    }

    /**
     * Scans a directory for files or subdirectories that match known LCMT naming patterns.
     */
    private boolean scanDirectoryForLcmt(Path directory) {
        if (!Files.isDirectory(directory)) {
            return false;
        }
        try (Stream<Path> entries = Files.list(directory)) {
            return entries.anyMatch(path ->
                LcmtFileNames.matches(path.getFileName().toString(), Files.isDirectory(path)));
        } catch (IOException e) {
            LOGGER.debug("Error scanning directory for LCMT: {}", directory, e);
            return false;
        }
    }
}
