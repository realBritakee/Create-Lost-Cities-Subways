# Changelog

All notable changes to this project will be documented in this file.

## [1.1.1] - 2026-06-25

### Fixed
- **Chunk Generation Crash:** Fixed a critical chunk generation crash that occurred when spawning subway stations. Create 1.21.1 removed the `powered` block state property from their `create:train_door` block. All `"powered=false"` properties were stripped from the palette JSONs to prevent the game from throwing a block state parsing exception.
- **Ghost Block Entity Lag / Freeze:** Fixed an issue where Lost Cities leaves behind "ghost" block entities when it uses `minecraft:structure_void` to clear blocks (e.g. slicing through a library). These ghost entities caused massive log spam (`Failed to create block entity`) that would freeze world generation and crash the JVM. Added a `ChunkCleanupListener` that automatically scrubs corrupt block entities from `pendingBlockEntities` during chunk loading.

## [1.1.0] - 2026-06-23

### Added
- **Lost Cities Autoloader:** Integrated automatic world-generation profile selection. New worlds will now automatically generate as Lost Cities worlds without requiring the player to manually select the profile in the world creation menu.
- **Configuration File:** Added config files inside the `config/create_cities_subways` directory to allow toggling the automatic profile feature.

### Changed
- **Architectural Shift:** Transitioned the mod from a zero-code `lowcodefml` datapack into a fully compiled Java mod to support the new Autoloader logic and event listeners.
- **Independent Builds:** Split the project into two entirely standalone projects (`forge-1.20.1` and `neoforge-1.21.1`) to allow parallel development and clean GitHub branching.

## [1.0.0] - 2026-06-23

### Added
- **Multi-Version Support:** Added an automated build system to simultaneously generate compiled jars for both **NeoForge 1.21.1** and **Forge 1.20.1** using explicit format specifications.
- **Create Subway Integration:** Added custom 16x16 parts for horizontal, vertical, and split railways using `create:track`.
- **Sealed End-Caps:** Added `rails_horizontal_end.json` and `rails_vertical_end.json` parts to properly seal off the ends of railway tunnels, preventing ocean water from flooding into the tunnels and crashing the game when contacting Create tracks.

### Changed
- **Focused Scope:** Removed all non-railway custom palettes, parts, and worldstyles (like `modern.json`) to allow default Lost Cities generation for buildings and streets.
- **Palette Optimization:** Updated all space (` `) and tilde (`~`) characters in the railway palettes to map to `minecraft:structure_void` instead of `minecraft:air`. This forces Lost Cities to overwrite and clear out all world generation blocks (stone, dirt, city foundations) when carving the 16x16 tunnels.
- **Citystyle Override:** Overrode `citystyle_common.json` to change `"railmain": "y"` to `"railmain": " "` (space). This disables a hardcoded quirk in Lost Cities that forcefully places additional lines of `stone_bricks` alongside tracks in horizontal tunnels.

### Fixed
- Fixed game-breaking crash (`NullPointerException` on chunk generation) caused by water flowing into Create tracks by introducing watertight end-caps.
- Fixed an issue where the 16x16 tunnels were filled with raw world generation blocks (stone bricks, ores, dirt) by migrating from `minecraft:air` to `minecraft:structure_void` in part palettes.
- Fixed a visual bug where raised lines of stone bricks appeared on the east and west axes next to the tracks by overriding the hardcoded `railmain` block placement in the city style.
- Fixed biome-related registry crashes by deleting the redundant `modern.json` worldstyle that contained outdated 1.20.1 biome references.
