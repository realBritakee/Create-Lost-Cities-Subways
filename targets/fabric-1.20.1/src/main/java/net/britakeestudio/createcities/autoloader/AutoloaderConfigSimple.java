package net.britakeestudio.createcities.autoloader;

import com.mojang.logging.LogUtils;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * Settings of the mod, in the same keys, defaults and comments as the NeoForge and Forge versions.
 * Fabric has no config system, so this reads a small TOML-style file: config/create_cities_subways-common.toml.
 */
public class AutoloaderConfigSimple {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String FILE_NAME = "create_cities_subways-common.toml";

    private static final List<ConfigValue<?>> VALUES = new ArrayList<>();

    /** One setting. {@link #get()} returns the value read from the file, or the default. */
    public static final class ConfigValue<T> {
        private final String key;
        private final String[] comment;
        private final T defaultValue;
        private final Function<String, T> parser;
        private volatile T value;

        private ConfigValue(String key, T defaultValue, Function<String, T> parser, String... comment) {
            this.key = key;
            this.defaultValue = defaultValue;
            this.value = defaultValue;
            this.parser = parser;
            this.comment = comment;
            VALUES.add(this);
        }

        public T get() {
            return value;
        }

        private String render() {
            StringBuilder out = new StringBuilder();
            for (String line : comment) {
                out.append('#').append(line.isEmpty() ? "" : " " + line).append('\n');
            }
            Object shown = defaultValue;
            out.append(key).append(" = ").append(shown instanceof String s ? quote(s) : String.valueOf(shown)).append('\n');
            return out.toString();
        }

        private void load(String raw) {
            try {
                value = parser.apply(raw);
            } catch (RuntimeException e) {
                LOGGER.warn("CreateCities: invalid value '{}' for '{}', using the default", raw, key);
                value = defaultValue;
            }
        }
    }

    public static final ConfigValue<Boolean> ENABLE_AUTOLOADER = new ConfigValue<>("enable_autoloader", true,
            AutoloaderConfigSimple::parseBoolean,
            "Enable the Lost Cities autoloader functionality");
    public static final ConfigValue<String> CONFIG_FILE_NAME = new ConfigValue<>("config_file_name", "example_preset",
            AutoloaderConfigSimple::parseString,
            "Name of the configuration file to load from config/create_cities_subways/ directory (without .json extension)");
    public static final ConfigValue<String> LOST_CITY_DIMENSION = new ConfigValue<>("lost_city_dimension", "minecraft:overworld",
            AutoloaderConfigSimple::parseString,
            "Dimension where Lost Cities should generate",
            "Use 'minecraft:overworld' for overworld, 'minecraft:the_nether' for nether, 'minecraft:the_end' for end",
            "Or specify a custom dimension like 'lostcities:lostcity'");
    public static final ConfigValue<Boolean> ENABLE_CUSTOM_SPAWN = new ConfigValue<>("enable_custom_spawn", false,
            AutoloaderConfigSimple::parseBoolean,
            "Enable custom player spawn dimension (separate from Lost Cities dimension)");
    public static final ConfigValue<String> PLAYER_SPAWN_DIMENSION = new ConfigValue<>("player_spawn_dimension", "minecraft:overworld",
            AutoloaderConfigSimple::parseString,
            "Dimension where players should spawn when joining the world",
            "This can be different from the Lost Cities dimension",
            "Only used if enable_custom_spawn is true");
    public static final ConfigValue<String> PLAYER_SPAWN_COORDINATES = new ConfigValue<>("player_spawn_coordinates", "",
            AutoloaderConfigSimple::parseString,
            "Coordinates where players should spawn in the format 'x,y,z'",
            "Example: '0,64,0' spawns at world center at Y level 64",
            "Leave empty to use default spawn location",
            "Only used if enable_custom_spawn is true");
    public static final ConfigValue<String> PLAYER_SPAWN_FACING = new ConfigValue<>("player_spawn_facing", "",
            AutoloaderConfigSimple::parseString,
            "Direction the player should face when spawning (in degrees)",
            "0=North, 90=East, 180=South, 270=West",
            "Leave empty to use default spawn facing",
            "Only used if enable_custom_spawn is true");

    private static volatile boolean loaded = false;

    private AutoloaderConfigSimple() {
    }

    public static boolean isLoaded() {
        return loaded;
    }

    /** Reads the file (writing it with the defaults first when missing). Call once at mod start. */
    public static void load() {
        Path file = FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
        try {
            if (!Files.exists(file)) {
                Files.writeString(file, renderDefaults(), StandardCharsets.UTF_8);
                LOGGER.info("CreateCities: wrote default config {}", file);
            }
            Map<String, String> raw = readKeyValues(Files.readAllLines(file, StandardCharsets.UTF_8));
            for (ConfigValue<?> value : VALUES) {
                String text = raw.get(value.key);
                if (text != null) {
                    value.load(text);
                }
            }
        } catch (IOException e) {
            LOGGER.error("CreateCities: could not read config {}, using defaults", file, e);
        }
        loaded = true;
    }

    private static String renderDefaults() {
        StringBuilder out = new StringBuilder("# Lost Cities Autoloader Configuration\n\n");
        for (ConfigValue<?> value : VALUES) {
            out.append(value.render()).append('\n');
        }
        return out.toString();
    }

    static Map<String, String> readKeyValues(List<String> lines) {
        Map<String, String> result = new HashMap<>();
        for (String line : lines) {
            String trimmed = line.trim();
            int equals = trimmed.indexOf('=');
            if (trimmed.startsWith("#") || equals < 1) {
                continue;
            }
            result.put(trimmed.substring(0, equals).trim(), trimmed.substring(equals + 1).trim());
        }
        return result;
    }

    private static Boolean parseBoolean(String raw) {
        if ("true".equalsIgnoreCase(raw)) {
            return true;
        }
        if ("false".equalsIgnoreCase(raw)) {
            return false;
        }
        throw new IllegalArgumentException(raw);
    }

    private static String parseString(String raw) {
        if (raw.length() >= 2 && raw.startsWith("\"") && raw.endsWith("\"")) {
            return raw.substring(1, raw.length() - 1).replace("\\\"", "\"").replace("\\\\", "\\");
        }
        throw new IllegalArgumentException(raw);
    }

    private static String quote(String text) {
        return "\"" + text.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }
}
