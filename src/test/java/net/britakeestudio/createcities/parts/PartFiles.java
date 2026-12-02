package net.britakeestudio.createcities.parts;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

/** Reads Lost Cities part and palette JSON files from the mod resources. */
final class PartFiles {
    static final Path RESOURCES = Path.of("src", "main", "resources");
    static final Path PALETTES = RESOURCES.resolve("data/createcities/lostcities/palettes");
    static final Path CORE_PARTS = RESOURCES.resolve("resourcepacks/subways_core/data/lostcities/lostcities/parts");
    static final Path LCMT_PARTS = RESOURCES.resolve("resourcepacks/lcmt_compat/data/lcmt/lostcities/parts/railway");

    /** One part: name, file and slices as slices[y][z].charAt(x). */
    record Part(String name, Path file, String refPalette, List<List<String>> slices) {
        char at(int x, int y, int z) {
            return slices.get(y).get(z).charAt(x);
        }

        int height() {
            return slices.size();
        }
    }

    private PartFiles() {
    }

    static List<Part> allParts() {
        List<Part> parts = new ArrayList<>();
        parts.addAll(partsIn(CORE_PARTS));
        parts.addAll(partsIn(LCMT_PARTS));
        return parts;
    }

    static List<Part> partsIn(Path dir) {
        try (Stream<Path> files = Files.list(dir)) {
            return files.filter(f -> f.toString().endsWith(".json")).sorted().map(PartFiles::readPart).toList();
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot list parts in " + dir, e);
        }
    }

    static Part readPart(Path file) {
        JsonObject json = readJson(file);
        String refPalette = json.has("refpalette") ? json.get("refpalette").getAsString() : null;
        List<List<String>> slices = new ArrayList<>();
        for (JsonElement slice : json.getAsJsonArray("slices")) {
            List<String> rows = new ArrayList<>();
            for (JsonElement row : slice.getAsJsonArray()) {
                rows.add(row.getAsString());
            }
            slices.add(rows);
        }
        return new Part(json.get("name").getAsString(), file, refPalette, slices);
    }

    /** Maps palette char to its block id (with block state) for a "createcities:xyz" palette reference. */
    static Map<Character, String> readPalette(String refPalette) {
        String fileName = refPalette.substring(refPalette.indexOf(':') + 1) + ".json";
        JsonArray entries = readJson(PALETTES.resolve(fileName)).getAsJsonArray("palette");
        Map<Character, String> palette = new HashMap<>();
        for (JsonElement entry : entries) {
            JsonObject obj = entry.getAsJsonObject();
            String block = obj.has("block") ? obj.get("block").getAsString() : obj.toString();
            palette.put(obj.get("char").getAsString().charAt(0), block);
        }
        return palette;
    }

    static boolean paletteExists(String refPalette) {
        return Files.exists(PALETTES.resolve(refPalette.substring(refPalette.indexOf(':') + 1) + ".json"));
    }

    private static JsonObject readJson(Path file) {
        try {
            return JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8)).getAsJsonObject();
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read " + file, e);
        }
    }
}
