package net.britakeestudio.createcities.autoloader;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AutoloaderConfigSimpleTest {
    @Test
    void readsKeysAndSkipsCommentsAndBlankLines() {
        Map<String, String> values = AutoloaderConfigSimple.readKeyValues(List.of(
                "# comment", "", "enable_autoloader = false", "  config_file_name = \"my preset\"  "));
        assertEquals("false", values.get("enable_autoloader"));
        assertEquals("\"my preset\"", values.get("config_file_name"));
        assertEquals(2, values.size());
    }

    @Test
    void defaultsAreTheSameAsOnTheOtherLoaders() {
        assertTrue(AutoloaderConfigSimple.ENABLE_AUTOLOADER.get());
        assertFalse(AutoloaderConfigSimple.ENABLE_CUSTOM_SPAWN.get());
        assertEquals("example_preset", AutoloaderConfigSimple.CONFIG_FILE_NAME.get());
        assertEquals("minecraft:overworld", AutoloaderConfigSimple.LOST_CITY_DIMENSION.get());
        assertEquals("", AutoloaderConfigSimple.PLAYER_SPAWN_COORDINATES.get());
    }
}
