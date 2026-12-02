package net.britakeestudio.createcities.parts;

import net.britakeestudio.createcities.parts.PartFiles.Part;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/** Checks the railway parts both packs ship to Lost Cities. */
class PartFilesTest {
    /** All tunnel parts carry their single Create track in this row (z), at y = 1 on flat ground. */
    private static final int TRACK_Z = 8;
    /** Height difference Lost Cities expects per ramp part (FLOORHEIGHT 6 per level). */
    private static final Map<String, Integer> RAMP_DROP = Map.of("rails_down1", 6, "rails_down2", 12);
    private static final Set<String> NOT_SOLID = Set.of(
            "minecraft:air", "minecraft:cave_air", "minecraft:void_air", "minecraft:structure_void", "minecraft:water");

    @TestFactory
    Stream<DynamicTest> everyPartCharIsInItsPalette() {
        return PartFiles.allParts().stream().map(part -> DynamicTest.dynamicTest(label(part), () -> checkPalette(part)));
    }

    @TestFactory
    Stream<DynamicTest> rampsHaveContinuousTrack() {
        return PartFiles.allParts().stream()
                .filter(part -> RAMP_DROP.containsKey(baseName(part)))
                .map(part -> DynamicTest.dynamicTest(label(part), () -> checkRamp(part, RAMP_DROP.get(baseName(part)))));
    }

    /**
     * Lost Cities skips plain minecraft:air when it places a part, so the tunnel interior would stay
     * filled with terrain. Ramps must carve with cave_air (found in game, 2026-12-02).
     */
    @TestFactory
    Stream<DynamicTest> rampsCarveWithCaveAir() {
        return PartFiles.allParts().stream()
                .filter(part -> RAMP_DROP.containsKey(baseName(part)))
                .map(part -> DynamicTest.dynamicTest(label(part), () -> {
                    Map<Character, String> palette = PartFiles.readPalette(part.refPalette());
                    assertFalse(palette.containsValue("minecraft:air"),
                            part.file() + ": palette " + part.refPalette() + " uses minecraft:air, use minecraft:cave_air");
                    assertTrue(palette.containsValue("minecraft:cave_air"), part.file() + ": no cave_air in palette");
                }));
    }

    /** File name without ".json"; part names differ per pack ("rails_down1" vs "lcmt:railway/rails_down1"). */
    private static String baseName(Part part) {
        String file = part.file().getFileName().toString();
        return file.substring(0, file.length() - ".json".length());
    }

    private static void checkPalette(Part part) {
        assertNotNull(part.refPalette(), part.file() + " has no refpalette");
        assertTrue(PartFiles.paletteExists(part.refPalette()), part.file() + ": palette " + part.refPalette() + " not found");
        Map<Character, String> palette = PartFiles.readPalette(part.refPalette());
        Set<Character> missing = new TreeSet<>();
        for (List<String> slice : part.slices()) {
            assertEquals(16, slice.size(), part.file() + ": every slice needs 16 rows");
            for (String row : slice) {
                assertEquals(16, row.length(), part.file() + ": every row needs 16 chars");
                row.chars().filter(c -> !palette.containsKey((char) c)).forEach(c -> missing.add((char) c));
            }
        }
        assertTrue(missing.isEmpty(), part.file() + ": chars missing in palette: " + missing);
    }

    /**
     * Low end at x = 0 (y = 1), high end at x = 15 (y = 1 + drop), one track block per x,
     * at most one block up per step, a slope shape on every rising step and solid ground under every track.
     */
    private static void checkRamp(Part part, int drop) {
        Map<Character, String> palette = PartFiles.readPalette(part.refPalette());
        int[] trackY = trackHeights(part, palette);
        List<String> problems = new ArrayList<>();
        for (int x = 0; x < 16; x++) {
            if (trackY[x] < 0) {
                problems.add("x=" + x + ": no track");
            }
        }
        if (!problems.isEmpty()) {
            fail(part.file() + ": track not continuous: " + problems);
        }
        assertEquals(1, trackY[0], part.file() + ": low end (x=0) must have its track at y=1");
        assertEquals(1 + drop, trackY[15], part.file() + ": high end (x=15) must have its track at y=" + (1 + drop));
        for (int x = 0; x < 16; x++) {
            checkStep(part, palette, trackY, x, problems);
        }
        assertTrue(problems.isEmpty(), part.file() + ": " + problems);
    }

    private static void checkStep(Part part, Map<Character, String> palette, int[] trackY, int x, List<String> problems) {
        String track = palette.get(part.at(x, trackY[x], TRACK_Z));
        if (x < 15) {
            int rise = trackY[x + 1] - trackY[x];
            if (rise < 0 || rise > 1) {
                problems.add("x=" + x + ": step of " + rise + " blocks");
            }
            boolean sloped = track.contains("shape=ae") || track.contains("shape=aw");
            if (rise == 1 && !sloped) {
                problems.add("x=" + x + ": rising step needs a slope track (ae/aw), found " + track);
            }
        }
        String below = blockId(palette.get(part.at(x, trackY[x] - 1, TRACK_Z)));
        if (NOT_SOLID.contains(below)) {
            problems.add("x=" + x + ": no ground under track (" + below + ")");
        }
    }

    /** Lowest track y for each x in the track row, or -1. Fails if a column holds more than one track. */
    private static int[] trackHeights(Part part, Map<Character, String> palette) {
        int[] trackY = new int[16];
        for (int x = 0; x < 16; x++) {
            trackY[x] = -1;
            for (int y = 1; y < part.height(); y++) {
                if (!palette.get(part.at(x, y, TRACK_Z)).startsWith("create:track[")) {
                    continue;
                }
                assertFalse(trackY[x] >= 0, part.file() + ": x=" + x + " has more than one track block");
                trackY[x] = y;
            }
        }
        return trackY;
    }

    private static String blockId(String block) {
        int bracket = block.indexOf('[');
        return bracket < 0 ? block : block.substring(0, bracket);
    }

    private static String label(Part part) {
        return PartFiles.RESOURCES.relativize(part.file()).toString().replace('\\', '/');
    }
}
