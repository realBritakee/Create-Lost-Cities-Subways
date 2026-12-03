package net.britakeestudio.createcities.autoloader;

import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.ModLoadingContext;
import org.slf4j.Logger;

import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraftforge.resource.PathPackResources;
import net.minecraft.network.chat.Component;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.event.AddPackFindersEvent;

import net.minecraftforge.fml.loading.FMLPaths;
import java.util.stream.Stream;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(LostCitiesAutoloaderMod.MODID)
public class LostCitiesAutoloaderMod {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "create_cities_subways";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public LostCitiesAutoloaderMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        LOGGER.info("Lost Cities Autoloader: Initializing mod");
        
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        
        // Register config event handlers on the mod bus (not the common bus)
        modEventBus.addListener(this::onConfigLoading);
        modEventBus.addListener(this::onConfigReloading);

        // Register ourselves for server and other game events we are interested in.
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(new TrackMirrorListener());

        // Register our mod's ForgeConfigSpec so that FML can create and load the config file for us
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, AutoloaderConfigSimple.SPEC);
        
        // Register the built-in compatibility datapack finder
        modEventBus.addListener(this::onAddPackFinders);
        
        LOGGER.info("Lost Cities Autoloader: Mod initialization complete");
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("Lost Cities Autoloader - Common Setup");
        
        // Setup configuration directory
        setupConfigDirectory();
        
        // Initialize dimension management
        LOGGER.info("Initializing dimension management features");
        
        // DON'T access config values during setup - this causes circular dependency
        LOGGER.info("Common setup complete - config will be accessed later during server startup");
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

    public void onAddPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.SERVER_DATA) {
            // Core Overrides
            Path corePath = ModList.get().getModFileById(MODID).getFile().findResource("resourcepacks", "subways_core");
            if (Files.exists(corePath)) {
                if (registerPack(event, "subways_core", "CreateCities Subways Core Overrides", true, corePath)) {
                    LOGGER.info("Lost Cities Autoloader: Registered subways_core built-in datapack");
                }
            }

            // Optional LCMT Compat (Gated)
            if (isLcmtPresent()) {
                Path resourcePath = ModList.get().getModFileById(MODID).getFile().findResource("resourcepacks", "lcmt_compat");
                if (Files.exists(resourcePath)) {
                    if (registerPack(event, "lcmt_compat", "CreateCities LCMT Compatibility", true, resourcePath)) {
                        LOGGER.info("Lost Cities Autoloader: LCMT detected - registered LCMT compatibility datapack");
                    }
                }
            } else {
                LOGGER.info("Lost Cities Autoloader: LCMT not detected - skipping LCMT compatibility datapack");
            }
        }
    }

    // Forge 43 (1.19.2): a RepositorySource is a BiConsumer of (pack consumer, pack constructor); the
    // metadata is read from the pack's own pack.mcmeta.
    private boolean registerPack(AddPackFindersEvent event, String name, String title, boolean required, Path path) {
        try {
            var packResources = new PathPackResources(
                    ModList.get().getModFileById(MODID).getFile().getFileName() + ":resourcepacks/" + name, path);
            PackMetadataSection metadata = packResources.getMetadataSection(PackMetadataSection.SERIALIZER);
            if (metadata == null) {
                LOGGER.error("Lost Cities Autoloader: {} pack.mcmeta not found or invalid", name);
                return false;
            }
            event.addRepositorySource((packConsumer, packConstructor) ->
                    packConsumer.accept(packConstructor.create(
                            "builtin/" + name,
                            Component.literal(title),
                            required,
                            () -> packResources,
                            metadata,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN,
                            false)));
            return true;
        } catch (Exception e) {
            LOGGER.error("Lost Cities Autoloader: failed to register {} datapack", name, e);
            return false;
        }
    }

    private boolean isLcmtPresent() {
        if (ModList.get().isLoaded("lcmt") || ModList.get().isLoaded("lostcities_modern_tweaks")) {
            LOGGER.debug("Found LCMT via ModList");
            return true;
        }

        Path modsDir = FMLPaths.MODSDIR.get();
        if (scanDirectoryForLcmt(modsDir)) {
            LOGGER.debug("Found LCMT in mods directory: {}", modsDir);
            return true;
        }

        Path globalDatapacks = FMLPaths.GAMEDIR.get().resolve("datapacks");
        if (scanDirectoryForLcmt(globalDatapacks)) {
            LOGGER.debug("Found LCMT in global datapacks directory: {}", globalDatapacks);
            return true;
        }

        return false;
    }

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

    @SubscribeEvent
    public void onServerAboutToStart(ServerAboutToStartEvent event) {
        LOGGER.info("Lost Cities Autoloader - Server About To Start (applying configuration early)");
        
        // This is the optimal time to apply Lost Cities configuration
        // It happens after configs are loaded but before world generation begins
        // At this point biome modifiers and world generation settings are being applied
        AutoloaderProfileManager.loadAndApplyConfiguration();
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("Lost Cities Autoloader - Server Starting");
        
        // Additional safety check - apply configuration again if needed
        // This ensures we catch any cases where the early application didn't work
        AutoloaderProfileManager.loadAndApplyConfiguration();
    }

    @SubscribeEvent
    public void onLevelLoad(LevelEvent.Load event) {
        // This gets called when a level is loaded - we can use this to ensure 
        // our profile is applied to new worlds, but only if config is ready
        if (event.getLevel().isClientSide()) {
            return; // Only process on server side
        }
        
        LOGGER.debug("Level loaded: {}", event.getLevel());
        
        // Try to apply the configuration when each world loads
        // This ensures we catch newly created worlds
        AutoloaderProfileManager.loadAndApplyConfiguration();
    }

    public void onConfigLoading(ModConfigEvent.Loading event) {
        if (event.getConfig().getSpec() == AutoloaderConfigSimple.SPEC) {
            LOGGER.info("Lost Cities Autoloader config loading detected");
            // Add targeted debugging for config values
            LOGGER.debug("Config loaded - enable_autoloader: {}", AutoloaderConfigSimple.ENABLE_AUTOLOADER.get());
            LOGGER.debug("Config loaded - config_file_name: {}", AutoloaderConfigSimple.CONFIG_FILE_NAME.get());
            LOGGER.debug("Config loaded - enable_custom_spawn: {}", AutoloaderConfigSimple.ENABLE_CUSTOM_SPAWN.get());
            LOGGER.debug("Config loaded - player_spawn_dimension: {}", AutoloaderConfigSimple.PLAYER_SPAWN_DIMENSION.get());
            LOGGER.debug("Config loaded - player_spawn_coordinates: {}", AutoloaderConfigSimple.PLAYER_SPAWN_COORDINATES.get());
            LOGGER.debug("Config loaded - player_spawn_facing: '{}'", AutoloaderConfigSimple.PLAYER_SPAWN_FACING.get());
            LOGGER.debug("Config loaded - lost_city_dimension: {}", AutoloaderConfigSimple.LOST_CITY_DIMENSION.get());
        }
    }

    public void onConfigReloading(ModConfigEvent.Reloading event) {
        if (event.getConfig().getSpec() == AutoloaderConfigSimple.SPEC) {
            LOGGER.info("Lost Cities Autoloader config reloading detected");
            // Add targeted debugging for config values
            LOGGER.debug("Config reloaded - enable_autoloader: {}", AutoloaderConfigSimple.ENABLE_AUTOLOADER.get());
            LOGGER.debug("Config reloaded - config_file_name: {}", AutoloaderConfigSimple.CONFIG_FILE_NAME.get());
            LOGGER.debug("Config reloaded - enable_custom_spawn: {}", AutoloaderConfigSimple.ENABLE_CUSTOM_SPAWN.get());
            LOGGER.debug("Config reloaded - player_spawn_dimension: {}", AutoloaderConfigSimple.PLAYER_SPAWN_DIMENSION.get());
            LOGGER.debug("Config reloaded - player_spawn_coordinates: {}", AutoloaderConfigSimple.PLAYER_SPAWN_COORDINATES.get());
            LOGGER.debug("Config reloaded - player_spawn_facing: '{}'", AutoloaderConfigSimple.PLAYER_SPAWN_FACING.get());
            LOGGER.debug("Config reloaded - lost_city_dimension: {}", AutoloaderConfigSimple.LOST_CITY_DIMENSION.get());
        }
    }

}
