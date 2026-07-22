package net.britakeestudio.createcities.autoloader;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.ModLoadingContext;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Mod(LostCitiesAutoloaderMod.MODID)
public class LostCitiesAutoloaderMod {

    public static final String MODID = "create_cities_subways";
    private static final Logger LOGGER = LogManager.getLogger();

    public LostCitiesAutoloaderMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        LOGGER.info("Lost Cities Autoloader: Initializing mod");

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::onConfigLoading);
        modEventBus.addListener(this::onConfigReloading);

        MinecraftForge.EVENT_BUS.register(this);

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, AutoloaderConfigSimple.SPEC);

        LOGGER.info("Lost Cities Autoloader: Mod initialization complete");
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("Lost Cities Autoloader - Common Setup");
        setupConfigDirectory();
        LOGGER.info("Initializing dimension management features");
        LOGGER.info("Common setup complete - config will be accessed later during server startup");
    }

    private void setupConfigDirectory() {
        try {
            Path configDir = Paths.get("config", "create_cities_subways");
            if (!Files.exists(configDir)) {
                Files.createDirectories(configDir);
                LOGGER.info("Created Lost Cities Autoloader configuration directory: {}", configDir);
                createExampleConfig(configDir);
            }
        } catch (IOException e) {
            LOGGER.error("Failed to create configuration directory", e);
        }
    }

    private void createExampleConfig(Path configDir) {
        try {
            Path exampleFile = configDir.resolve("create_subway.json");
            if (!Files.exists(exampleFile)) {
                String exampleContent = """
                    {
                        "profile": "create_subway",
                        "description": "Create Subway profile - only subways and streets",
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

            Path dimensionExampleFile = configDir.resolve("custom_dimension_example.json");
            if (!Files.exists(dimensionExampleFile)) {
                String dimensionExampleContent = """
                    {
                        "profile": "tallbuildings",
                        "description": "Example configuration for custom dimensions",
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

    @SubscribeEvent
    public void onServerAboutToStart(ServerAboutToStartEvent event) {
        LOGGER.info("Lost Cities Autoloader - Server About To Start (applying configuration early)");
        AutoloaderProfileManager.loadAndApplyConfiguration();
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("Lost Cities Autoloader - Server Starting");
        AutoloaderProfileManager.loadAndApplyConfiguration();
    }

    public void onConfigLoading(ModConfigEvent.Loading event) {
        if (event.getConfig().getSpec() == AutoloaderConfigSimple.SPEC) {
            LOGGER.info("Lost Cities Autoloader config loading detected");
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
