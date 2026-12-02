# TASKS

Status: IN PROGRESS
Task: Hotfix 1.1.3
Plan step: Steps 1-3 done (working version on branch `ramp-rebuild-1.1.3`), Step 5 (1.20.1 port) next, Step 4 (railmain fix, cleanup) before the release (PLAN.md)
Updated: 2026-12-02

## Current: Step 4: railmain and dead code (2026-12-02, branch `mc_1201`; 1.20.1 port is committed as `a33bf84c`, not pushed)
- [x] Check railmain: in Lost Cities 7.5.9 `common.json` the char `" "` is `minecraft:air` (upstream default for railmain is `"y"`). Scan of both 1.20.1 test worlds (8416 chunks, 520 with ramp track): 0 chunks contain `minecraft:structure_void`. So railmain causes no void blocks; no change needed (UNVERIFIED on 1.21.1; same data).
- [x] Check dead code: `AutoloaderConfig`, `AutoloaderConfigNew`, `ConfigFileWatcher` are referenced nowhere. `DimensionManager` IS used by `AutoloaderProfileManager` (lines 156, 376): the PLAN entry was wrong, keep it.
- [x] Deleted the 3 unused classes (`git rm`, staged, not committed; Chris OK 2026-12-02). Proof: `gradlew test build` green on 1.20.1: 57 tests, 0 failures, 0 errors; jar `create-lost-cities-subways-1.20.1-1.1.3.jar` has no test classes and none of the removed classes.
- [x] Same deletion on `mc_1211` (commit `16e6a784`); both branches are pushed (checked 2026-12-02: `origin/mc_1201` = `79c9e44d`, `origin/mc_1211` = `16e6a784`). Ramp parts, palettes, `TrackShapeFix` and tests are identical on both branches; only the loader API differs in `TrackMirrorListener`.
- [x] 1.1.3 CHANGELOG entry and README known-limitation note added on `mc_1201` (matches `mc_1211`, plus a "Removed" line).
- [x] Release prep, `mc_1201` (commit `0088dde2`, local, not pushed): `release.yml` (hub flow), 4 scripts, 2 script tests, `mod_loader=forge`, CI Java override, `copyToUnifiedMods` skipped in CI. Checked 2026-12-02: `release.yml` differs from the template copy only by the project values (UNVERIFIED: no real Actions run yet).
- [ ] Open before a tag (nothing is published before Chris says OK): (a) DONE 2026-12-02: same release files on `mc_1211` (local commit, not pushed; `mod_loader=neoforge`, CI skip of `copyToUnifiedMods`; both script tests green; build not run); (b) DONE on `mc_1201` 2026-12-02 (uncommitted): `required_dependencies=create the-lost-cities` (search results show both slugs on CurseForge and Modrinth; live pages not opened, UNVERIFIED; same line still missing on `mc_1211`); (c) `HUB_TOKEN` secret (Chris); (d) DONE on `mc_1201` 2026-12-02 (uncommitted): heading is now `## [1.1.3]`; (e) push `mc_1201`, hub and template (all local); (f) Actions run kind `test`, then real release.

## Done: Step 5a: Port to 1.20.1 (branch `ramp-port-1.20.1`, based on `origin/mc_1201`)
Done when: the same ramps, `TrackMirrorListener`/`TrackShapeFix` (Forge event names!), tests and version 1.1.3 work on 1.20.1; in-game check in `Create Cities 1.20.1` (new world, both ramp directions, water sealing).

- [x] Build: ramp palettes + 4 part files (core + LCMT) copied from the 1.21.1 branch; station palettes and both `pack.mcmeta` files NOT copied (1.21-specific: `train_door` properties, pack_format 48).
- [x] Build: `TrackMirrorListener` ported to Forge (`TickEvent.ServerTickEvent` END phase, `new ResourceLocation("create","track")`), registered in `LostCitiesAutoloaderMod`; `LcmtFileNames` used for the LCMT scan; `ChunkCleanupListener` NOT ported (not on the 1.20.1 branch; its reflection uses a mapped field name that does not exist in production Forge).
- [x] Build: version 1.1.3 in `build.gradle`, `gradle.properties`, `mods.toml`; test setup (JUnit, Gson) added to `build.gradle`; `org.gradle.java.home` points to `jdk-21.0.12.1`.
- [x] Test (automatic): `gradlew test` green on 1.20.1. Proof: 57 tests, 0 failures, 0 errors (48 part checks, 5 `TrackShapeFixTest`, 4 `LcmtFileNamesTest`); main code compiles against Forge 1.20.1-47.3.0; `gradlew build` makes `create-lost-cities-subways-1.20.1-1.1.3.jar` (no test classes inside).
- [x] Test (in game, Chris, 2026-12-02): new 1.20.1 world (Create 6.0.8, Lost Cities 7.5.9, no LCMT), "passt alles" - ramps, both directions and water sealing OK. Not separately checked: LCMT pack on 1.20.1, train ride (known limitation).
- [x] Port step done. Handoff: uncommitted on branch `ramp-port-1.20.1` (not pushed). Next: Step 4 (railmain fix, dead code), then release prep.
- Test jar deployed (2026-12-02): `...\Instances\Create Cities 1.20.1\mods\create-lost-cities-subways-1.20.1-1.1.3-ramptest.jar`; the old 1.1.1 jar there is renamed `.disabled` (rename back to undo). Instance has Create 6.0.8 and Lost Cities 7.5.9, no LCMT.
- Run Gradle on this branch with `JAVA_HOME=C:/Program Files/Java/jdk-21.0.12.1` and `-x copyToUnifiedMods` (that task copies outside the project). Gradle finds its own JDK 17 in `~/.gradle/jdks`.
- Not on the 1.20.1 branch: README/CHANGELOG 1.1.3 entries (still on `ramp-rebuild-1.1.3`), `ChunkCleanupListener`.
Order after it: Step 4 (railmain fix, dead code), release like `fallout-gunpack` (PLAN.md "Release"), then the "train-ready ramps" version (PLAN.md).

## Done: Step 3: Rebuild the 12-block ramp (rails_down2)
Done when: the check passes for all parts, and in-game the full descent surface -> tunnel looks complete in both directions.

- [x] Build: new `rails_down2` (core + LCMT pack): drop 12, slope x=2..13 (`shape=ae`), flat x=0..1 at y=1 and x=14..15 at y=13; 22 slices. Generated with scratchpad `genramp.js 12 2 ...`; the same generator with `6 4` reproduces `rails_down1` byte for byte.
- [x] Build: `rails_down2_palette.json` = same blocks as `rails_down1_palette.json` (real ids only).
- [x] Test (automatic): `gradlew test` fully green. Proof: 48 tests, 0 failures, 0 errors (4 ramp checks incl. both `rails_down2` files).
- [x] Test (in game): new 1.21.1 world, both ramps, both directions, checked by Chris; mirrored track and water sealing confirmed (see notes below).
- [x] Handoff check: branch `ramp-rebuild-1.1.3`, commits up to `e3864685`, README/CHANGELOG note the train limitation.

Notes:
- Run Gradle with `-Dorg.gradle.java.home="C:/Program Files/Java/jdk-21.0.12.1"` until Step 4.
- Ramp rules the test enforces: track row z=8, low end x=0 at y=1, high end x=15 at y=1+drop, one block up per step at most, `shape=ae`/`aw` on rising steps, solid block under every track.
- Generator (not in the repo; rewritten 2026-12-02 in the session scratchpad, may be gone): scratchpad `genramp.js <drop> <riseStartX> <name> <palette> <out>`. Layout of `rails_down1` for reference: walls z=2..3 / 13..14 (cyan terracotta), floor polished deepslate, roof quartz at trackY+8, air inside, glowstone at trackY+3 every 4 blocks, flat track `xo`, slope track `ae`, stairs beside the slope.
- Use only real block ids (Lessons 2026-12-02: `smooth_stone_stairs` does not exist; `polished_andesite_stairs` is used).
- To test a build: copy jar to `...\Instances\Create Cities 1.21.1\mods\create-lost-cities-subways-1.21.1-1.1.2-ramptest.jar` (my own test file) only with Minecraft closed. The old jar there is `.disabled`, LCMT jar is `.disabled` too.

## Decisions
- If a train cannot drive the ramp, release anyway; train-ready ramps go to the new mod (Chris, 2026-12-02).
- Step 2 ticked without a train test (Chris, 2026-12-02); train test moves to Step 3/5.
- Extra fix (2026-12-02): a launcher-disabled `lostcities-modern-tweaks-*.jar.disabled` counted as "LCMT present", so every chunk failed. Fixed with `LcmtFileNames` + `LcmtFileNamesTest`.

- First in-game test of `rails_down2` (2026-12-02): tunnel interior full of terrain (stone/dirt), track inside solid ground. Cause: Lost Cities does not place plain `minecraft:air` from a part; the original parts used `minecraft:cave_air`. Fix: `.` = `minecraft:cave_air` in both ramp palettes + test `rampsCarveWithCaveAir`. This also affects `rails_down1` (Step 2's in-game proof was in a hollow spot). Retest both ramps in a NEW world.

- cave_air fix confirmed in game by Chris (2026-12-02), committed on branch `ramp-rebuild-1.1.3`. Next tweak: the stairs at z=7 and z=9 beside the slope track are removed (`.`), because the Create track model is 3 wide; built and tested automatically (52 green), in-game check open.

- Mirrored ramps (2026-12-02, Chris): Lost Cities keeps `shape=ae` after mirroring, so the slope pointed the wrong way (seen at chunk 12,-11). Java fix with Chris's OK: `TrackMirrorListener` + `TrackShapeFix` (+ `TrackShapeFixTest`) flips `ae`/`aw` on chunk load from where the next higher track is. Also stopped the low-end corner leak with solid blocks at x=0. Built, 57 tests green; in-game check open (also 1.20.1 port later).

- In-game result (Chris, 2026-12-02, new world): mirrored ramp now has `shape=aw` (seen at 182,71,-168), log shows the "turned ... mirrored slope track" line twice; two quartz corner blocks per ramp end seen on both orientations (e.g. 127,79,-164/-172 and 176,79,-164/-172). Full quartz row at x=0 was dropped (hung under the roof in joined tunnels). Open: train test, `rails_down1` slope from the side, 1.20.1 port of the listener.

- Train test (Chris, 2026-12-02): trains do not pass the ramp (too steep, track probably not connected). Not fixed in 1.1.3; documented as a known limitation in README and CHANGELOG. Train-ready ramps = later work (new mod or a new track approach).
- Step 3 closed by Chris: "this is a working version". Next: 1.20.1 port, then release prep like `fallout-gunpack` (release.yml with `mc-publish`, tag decides release type, CHANGELOG, README version table, Chris checks both sites and gives the OK before the tag).

## Ruled out (with why)
- `minecraft:smooth_stone_stairs` (does not exist; chunk generation failed) -> `polished_andesite_stairs`.

## Next
- [ ] Step 4: railmain fix and code cleanup
- [ ] Step 5: Port to 1.20.1 and release prep

## Later
- Train test over the flat -> slope kinks (open, unverified).
- Look at the `rails_down1` slope from the side in game (only tunnel interior and roof seen so far).

## Done
- [x] Step 1: Automatic part check. Proof: `gradlew test` ran 44 checks, 4 failed on the old ramps; jar had no test classes.
- [x] Step 2: Rebuild the 6-block ramp (`rails_down1`). Proof: `gradlew test` passes for `rails_down1` in core and LCMT pack (48 checks, only `rails_down2` red); in game (1.21.1, new world, core pack) no chunk error, closed tunnel with roof, lights and continuous flat track seen in screenshots. Unverified: slope seen from the side, train, mirrored direction, LCMT pack in game.
