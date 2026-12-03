package net.britakeestudio.createcities.autoloader;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LcmtFileNamesTest {
    @Test
    void enabledJarOrZipMatches() {
        assertTrue(LcmtFileNames.matches("lostcities-modern-tweaks-v2.1.1.jar", false));
        assertTrue(LcmtFileNames.matches("Lost-Cities-Modern-Tweaks.zip", false));
        assertTrue(LcmtFileNames.matches("lcmt-1.0.zip", false));
    }

    @Test
    void datapackFolderMatches() {
        assertTrue(LcmtFileNames.matches("lostcities-modern-tweaks", true));
    }

    @Test
    void launcherDisabledFileDoesNotMatch() {
        assertFalse(LcmtFileNames.matches("lostcities-modern-tweaks-v2.1.1.jar.disabled", false));
        assertFalse(LcmtFileNames.matches("lcmt-1.0.zip.disabled", false));
    }

    @Test
    void unrelatedFilesDoNotMatch() {
        assertFalse(LcmtFileNames.matches("lostcities-1.21-8.4.8.jar", false));
        assertFalse(LcmtFileNames.matches("lostcities-modern-tweaks-notes.txt", false));
    }
}
