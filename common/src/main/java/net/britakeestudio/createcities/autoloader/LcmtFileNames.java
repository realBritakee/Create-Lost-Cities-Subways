package net.britakeestudio.createcities.autoloader;

import java.util.Locale;

/** Decides whether a file or folder name belongs to an enabled Lost Cities Modern Tweaks (LCMT) download. */
final class LcmtFileNames {
    private LcmtFileNames() {
    }

    /**
     * True for an LCMT jar, zip or datapack folder. A launcher-disabled file such as
     * "lostcities-modern-tweaks-v2.1.1.jar.disabled" does not count: the pack is not loaded.
     */
    static boolean matches(String fileName, boolean isDirectory) {
        String name = fileName.toLowerCase(Locale.ROOT);
        boolean archive = name.endsWith(".jar") || name.endsWith(".zip");
        if (!archive && !isDirectory) {
            return false;
        }
        return name.contains("lostcities-modern-tweaks")
            || name.contains("lost-cities-modern-tweaks")
            || name.contains("lostcitiesmoderntweaks")
            || (name.startsWith("lcmt") && archive);
    }
}
