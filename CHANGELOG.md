# Create: Lost Cities Subways Changelog

## [1.2.0] - 2026-12-03 - multi-version release (mostly untested in game)

### Fixed
- Fabric 26.2 and 26.3: station chunks failed with `Block create:train_door does not have property 'visible'`. Create Fly 26.x removed that property, so these two jars use their own `station_openroof_palette` without it.
- Forge 1.18.2: stair and station palettes failed with `Block minecraft:..._leaves does not have property 'waterlogged'` (leaves are not waterloggable in 1.18.2). These palettes are now overridden for that jar, which also stopped the Lost Cities `huge1`/`huge2` chunk errors.

### Added
- Fabric 26.x needs the Forge Config API Port mod (Lost Cities Fabric requires it).
- Ten more jars from one code base: NeoForge 26.1.2, 26.2 and 26.3; Fabric 1.20.1, 1.21.8, 1.21.10, 1.21.11, 26.2 and 26.3; Forge 1.19.2 and 1.18.2. Fabric has the full feature set (autoloader, custom spawn, ghost cleanup, mirror fix). The Fabric config is `config/create_cities_subways-common.toml` with the same keys as the other loaders.
- One release now holds all jars (tag `vX.Y.Z`, no `+<minecraft>`).

### Changed
- Source layout: shared data, code and tests in `common/`, loader code in `targets/<loader>-<minecraft>/`. The 1.21.1 and 1.20.1 jars have the same data as 1.1.3.

### Known limitations
- Only the 1.21.1 and 1.20.1 jars were played. All new jars build and pass the data checks but are not yet tested in game (loader events, pack formats, Lost Cities and Create mod ids on Fabric, config file name on 26.x).
- Create trains still cannot ride down the ramps (unchanged from 1.1.3).

## [1.1.3] - 2026-12-02 - ramp hotfix (NeoForge 1.21.1)

### Fixed
- Both ramp parts (`rails_down1`, 6 blocks, and `rails_down2`, 12 blocks) are rebuilt: closed tunnel with floor, walls, roof and lights, and a continuous Create slope track (`shape=ae`), no more missing blocks or sand walls where the ramps meet.
- Tunnel interior is carved with `cave_air`. Lost Cities skips plain air in parts, so the old ramps stayed full of terrain.
- Ramps that Lost Cities places mirrored (rising west) had slope track pointing the wrong way. `TrackMirrorListener` turns `ae` to `aw` shortly after the chunk loads.
- Tunnel cells at a chunk edge that touch water in the neighbouring chunk are closed with quartz, so a flooded neighbour cannot pour into a ramp.
- A launcher-disabled `lostcities-modern-tweaks-*.jar.disabled` no longer counts as "LCMT installed" (it made every chunk fail).

### Added
- Automatic check of all railway parts and palettes (`gradlew test`, 57 tests, not part of the jar).

### Known limitations
- Create trains cannot ride down the ramps yet: the 1:1 slope is too steep for them and the flat and slope track are probably not connected. The ramps are walkable and look complete. Train-ready ramps need a different way to place the track without breaking the tunnels again.
- Not yet tested: the slope seen from the side, and the LCMT compatibility pack in game.

## [1.1.2] - 2026-07-22

### Fixed
- Gated `lcmt_compat` built-in datapack registration behind multi-layer detection for Lost Cities Modern Tweaks (mod ID or file scanning in `mods/` and `datapacks/`), resolving chunk generation errors when LCMT is not installed.
- Fixed stale config spec reference in `AutoloaderProfileManager`.

## [1.1.1] - 2026-06-25

### Changed
- Fixed broken chunk generation issues.
- Added various compatibility updates.
- Bumped version to `1.1.1` for both Forge 1.20.1 and NeoForge 1.21.1 distributions.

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
