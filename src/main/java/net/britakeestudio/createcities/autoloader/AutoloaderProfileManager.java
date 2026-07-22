package net.britakeestudio.createcities.autoloader;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraftforge.fml.ModList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

/**
 * Manages the automatic profile loading and application for Lost Cities.
 *
 * Adapted for 1.19.2: the Lost Cities Config class structure and reflection targets
 * are verified against mcjty.lostcities.setup.Config from LostCities-1.19.
 */
public class AutoloaderProfileManager {
    private static final Logger LOGGER = LogManager.getLogger();

    private static boolean lostCitiesLoaded = false;
    private static Class<?> configClass = null;
    private static Field profileFromClientField = null;
    private static Field jsonFromClientField = null;
    private static Class<?> profileSetupClass = null;
    private static Field standardProfilesField = null;

    static {
        checkLostCitiesAvailability();
    }

    private static void checkLostCitiesAvailability() {
        lostCitiesLoaded = ModList.get().isLoaded("lostcities");

        if (lostCitiesLoaded) {
            try {
                // Lost Cities 1.19 Config class path (same as 1.20)
                configClass = Class.forName("mcjty.lostcities.setup.Config");

                Field pf = configClass.getDeclaredField("profileFromClient");
                pf.setAccessible(true);
                profileFromClientField = pf;

                Field jf = configClass.getDeclaredField("jsonFromClient");
                jf.setAccessible(true);
                jsonFromClientField = jf;

                // ProfileSetup class (same path in 1.19)
                profileSetupClass = Class.forName("mcjty.lostcities.config.ProfileSetup");
                Field sf = profileSetupClass.getDeclaredField("STANDARD_PROFILES");
                sf.setAccessible(true);
                standardProfilesField = sf;

                LOGGER.info("Successfully connected to Lost Cities mod (1.19.2)");

            } catch (Exception e) {
                LOGGER.error("Failed to connect to Lost Cities mod", e);
                lostCitiesLoaded = false;
            }
        } else {
            LOGGER.warn("Lost Cities mod not found - autoloader will not function");
        }
    }

    public static void loadAndApplyConfiguration() {
        LOGGER.info("Loading and applying Lost Cities Autoloader configuration");

        if (!lostCitiesLoaded) {
            LOGGER.warn("Lost Cities mod not available - cannot apply autoloader configuration");
            return;
        }

        if (!AutoloaderConfigSimple.SPEC.isLoaded()) {
            LOGGER.info("Config not loaded yet, will retry later");
            return;
        }

        try {
            boolean enabledValue = AutoloaderConfigSimple.ENABLE_AUTOLOADER.get();
            LOGGER.debug("Autoloader enabled: {}", enabledValue);
            if (!enabledValue) {
                LOGGER.info("Lost Cities Autoloader is disabled in configuration");
                return;
            }
        } catch (Exception e) {
            LOGGER.warn("Config value not ready yet: {}", e.getMessage());
            return;
        }

        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> standardProfiles = (Map<String, Object>) standardProfilesField.get(null);
            if (standardProfiles == null || standardProfiles.isEmpty()) {
                LOGGER.info("Lost Cities profiles not loaded yet, will retry later");
                return;
            }
            LOGGER.debug("Lost Cities has {} profiles available", standardProfiles.size());
        } catch (Exception e) {
            LOGGER.warn("Cannot access Lost Cities profiles yet: {}", e.getMessage());
            return;
        }

        try {
            Path configDir = Paths.get("config", "create_cities_subways");
            if (!Files.exists(configDir)) {
                LOGGER.info("No autoloader configuration directory found - no profile will be applied");
                return;
            }

            String configFileName;
            try {
                configFileName = AutoloaderConfigSimple.CONFIG_FILE_NAME.get() + ".json";
                LOGGER.debug("Using config file: {}", configFileName);
            } catch (Exception e) {
                LOGGER.warn("Cannot access config file name setting, using default");
                configFileName = "survival_cities.json";
            }

            Path configFile = configDir.resolve(configFileName);
            if (Files.exists(configFile)) {
                LOGGER.info("Loading configuration file: {}", configFileName);
                loadConfigurationFile(configFile);
            } else {
                LOGGER.warn("Configuration file not found: {} - no profile will be applied", configFileName);
            }

            applyDimensionConfiguration();

        } catch (Exception e) {
            LOGGER.error("Failed to load autoloader configuration", e);
        }
    }

    private static void applyDimensionConfiguration() {
        try {
            boolean enableCustomSpawn = AutoloaderConfigSimple.ENABLE_CUSTOM_SPAWN.get();
            String playerSpawnDimension = AutoloaderConfigSimple.PLAYER_SPAWN_DIMENSION.get();
            String lostCityDimension = AutoloaderConfigSimple.LOST_CITY_DIMENSION.get();

            LOGGER.info("Profile Manager - Dimension configuration:");
            LOGGER.info("  Enable custom spawn: {}", enableCustomSpawn);
            LOGGER.info("  Player spawn dimension: {}", playerSpawnDimension);
            LOGGER.info("  Lost city dimension: {}", lostCityDimension);

            DimensionManager.applyDimensionConfiguration();

        } catch (Exception e) {
            LOGGER.error("Failed to apply dimension configuration", e);
        }
    }

    private static void loadConfigurationFile(Path configFile) {
        try {
            String content = Files.readString(configFile);
            JsonObject config = JsonParser.parseString(content).getAsJsonObject();
            String profileName = config.get("profile").getAsString();
            LOGGER.info("Loading autoloader configuration: {} -> {}", configFile.getFileName(), profileName);
            applyProfileToLostCities(profileName, config);
        } catch (Exception e) {
            LOGGER.error("Failed to load configuration file: {}", configFile, e);
        }
    }

    @SuppressWarnings("unchecked")
    private static void applyProfileToLostCities(String profileName, JsonObject config) {
        try {
            Map<String, Object> standardProfiles = (Map<String, Object>) standardProfilesField.get(null);

            LOGGER.info("Attempting to apply profile '{}' to Lost Cities", profileName);
            LOGGER.info("Available Lost Cities profiles: {}", standardProfiles.keySet());

            if (standardProfiles.containsKey(profileName)) {
                JsonObject settings = (config.has("settings") && config.get("settings").isJsonObject())
                        ? config.getAsJsonObject("settings") : null;
                boolean hasSettings = settings != null && settings.size() > 0;

                String effectiveProfile = profileName;
                String customJson = "";

                if (hasSettings) {
                    String built = buildCustomizedJson(standardProfiles, profileName, settings);
                    if (built != null) {
                        effectiveProfile = "customized";
                        customJson = built;
                    } else {
                        LOGGER.warn("Falling back to base profile '{}' without custom settings", profileName);
                    }
                }

                String currentProfile = (String) profileFromClientField.get(null);
                LOGGER.info("Current Lost Cities profile: '{}', changing to: '{}'", currentProfile, effectiveProfile);

                profileFromClientField.set(null, effectiveProfile);
                jsonFromClientField.set(null, customJson);

                LOGGER.info("Profile change verification: new profile is '{}'",
                        (String) profileFromClientField.get(null));

                if (hasSettings && "customized".equals(effectiveProfile)) {
                    LOGGER.info("Applied custom settings for base profile '{}' via 'customized' profile", profileName);
                    LOGGER.info("Customized profile JSON: {}", customJson);
                }

                refreshLostCitiesConfig();
                applyDimensionSpecificConfiguration(effectiveProfile);

                LOGGER.info("✓ Successfully applied Lost Cities profile: '{}'", effectiveProfile);

            } else {
                LOGGER.warn("✗ Profile '{}' not found in Lost Cities - available profiles: {}",
                           profileName, standardProfiles.keySet());
            }

        } catch (Exception e) {
            LOGGER.error("✗ Failed to apply profile to Lost Cities", e);
        }
    }

    private static String buildCustomizedJson(Map<String, Object> standardProfiles, String baseProfileName,
                                              JsonObject userSettings) {
        try {
            Object baseProfile = standardProfiles.get(baseProfileName);
            if (baseProfile == null) {
                LOGGER.warn("Base profile '{}' not found - cannot build customized settings", baseProfileName);
                return null;
            }

            Method toJson = baseProfile.getClass().getMethod("toJson", boolean.class);
            Object result = toJson.invoke(baseProfile, false);
            if (!(result instanceof JsonObject)) {
                LOGGER.warn("Unexpected toJson result for profile '{}': {}", baseProfileName, result);
                return null;
            }
            JsonObject fullJson = (JsonObject) result;

            for (Map.Entry<String, JsonElement> entry : userSettings.entrySet()) {
                String key = entry.getKey();
                boolean applied = false;
                for (Map.Entry<String, JsonElement> category : fullJson.entrySet()) {
                    if (!category.getValue().isJsonObject()) {
                        continue;
                    }
                    JsonObject categoryObj = category.getValue().getAsJsonObject();
                    if (categoryObj.has(key)) {
                        categoryObj.add(key, entry.getValue());
                        applied = true;
                        LOGGER.info("Applied custom setting '{}' = {} (category '{}')",
                                key, entry.getValue(), category.getKey());
                        break;
                    }
                }
                if (!applied) {
                    LOGGER.warn("Ignoring unknown Lost Cities setting '{}' - no such option in profile '{}'",
                            key, baseProfileName);
                }
            }

            return fullJson.toString();
        } catch (Exception e) {
            LOGGER.error("Failed to build customized profile JSON for base profile '{}'", baseProfileName, e);
            return null;
        }
    }

    private static void refreshLostCitiesConfig() {
        try {
            Method resetMethod = configClass.getDeclaredMethod("resetProfileCache");
            resetMethod.setAccessible(true);
            resetMethod.invoke(null);
        } catch (Exception e) {
            // Try the 1.19 method name "reset" as fallback
            try {
                Method resetMethod = configClass.getDeclaredMethod("reset");
                resetMethod.setAccessible(true);
                resetMethod.invoke(null);
            } catch (Exception e2) {
                LOGGER.debug("Could not refresh Lost Cities config cache", e2);
            }
        }

        // Increment dirty counter to force cache refresh
        try {
            Class<?> featureClass = Class.forName("mcjty.lostcities.worldgen.LostCityFeature");
            Field dirtyCounterField = featureClass.getDeclaredField("globalDimensionInfoDirtyCounter");
            dirtyCounterField.setAccessible(true);
            int currentValue = dirtyCounterField.getInt(null);
            dirtyCounterField.setInt(null, currentValue + 1);
        } catch (Exception e) {
            LOGGER.debug("Could not increment dirty counter (optional)", e);
        }
    }

    public static boolean isLostCitiesAvailable() {
        return lostCitiesLoaded;
    }

    public static void listAvailableProfiles() {
        if (!lostCitiesLoaded) {
            LOGGER.info("Lost Cities not available");
            return;
        }
        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> standardProfiles = (Map<String, Object>) standardProfilesField.get(null);
            LOGGER.info("Available Lost Cities profiles: {}", standardProfiles.keySet());
        } catch (Exception e) {
            LOGGER.error("Failed to list available profiles", e);
        }
    }

    private static void applyDimensionSpecificConfiguration(String profileName) {
        try {
            String lostCityDimension = DimensionManager.getLostCityDimensionConfiguration();

            if (!"minecraft:overworld".equals(lostCityDimension)) {
                LOGGER.info("Configuring Lost Cities profile '{}' for dimension: {}", profileName, lostCityDimension);

                try {
                    Class<?> lostCitiesConfig = Class.forName("mcjty.lostcities.setup.Config");
                    Field dimensionsField = lostCitiesConfig.getDeclaredField("dimensionsWithProfiles");
                    dimensionsField.setAccessible(true);

                    @SuppressWarnings("unchecked")
                    java.util.List<String> dimensionProfiles = (java.util.List<String>) dimensionsField.get(null);

                    if (dimensionProfiles != null) {
                        String dimensionProfileEntry = lostCityDimension + "=" + profileName;
                        boolean found = false;
                        for (int i = 0; i < dimensionProfiles.size(); i++) {
                            String entry = dimensionProfiles.get(i);
                            if (entry.startsWith(lostCityDimension + "=")) {
                                dimensionProfiles.set(i, dimensionProfileEntry);
                                found = true;
                                LOGGER.info("Updated Lost Cities dimension profile: {}", dimensionProfileEntry);
                                break;
                            }
                        }
                        if (!found) {
                            dimensionProfiles.add(dimensionProfileEntry);
                            LOGGER.info("Added Lost Cities dimension profile: {}", dimensionProfileEntry);
                        }
                        LOGGER.info("Lost Cities dimensions with profiles: {}", dimensionProfiles);
                    }

                } catch (ClassNotFoundException e) {
                    LOGGER.warn("Lost Cities config class not found - dimension configuration not applied");
                } catch (NoSuchFieldException e) {
                    LOGGER.warn("Lost Cities dimensionsWithProfiles field not found - dimension configuration not applied");
                } catch (Exception e) {
                    LOGGER.warn("Failed to modify Lost Cities dimension configuration: {}", e.getMessage());
                }
            }

        } catch (Exception e) {
            LOGGER.error("Failed to apply dimension-specific configuration", e);
        }
    }
}
