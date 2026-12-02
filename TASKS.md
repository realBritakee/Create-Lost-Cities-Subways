# TASKS

Status: IN PROGRESS
Task: Hotfix 1.1.3
Plan step: Steps 1-3 done (working version on branch `ramp-rebuild-1.1.3`), Step 5 (1.20.1 port) next, Step 4 (railmain fix, cleanup) before the release (PLAN.md)
Updated: 2026-12-02

## Current step: Step 5: Port to 1.20.1 (branch `mc_1201`)
Done when: the same ramps, `TrackMirrorListener`/`TrackShapeFix` (Forge event names!), tests and version 1.1.3 work on 1.20.1; in-game check in `Create Cities 1.20.1` (new world, both ramp directions, water sealing).
Open before starting: read `mc_1201` and its Forge API (ChunkEvent.Load, TickEvent.ServerTickEvent, Create 1.20.1 track block id/`shape` property); `Lost Cities` 1.20.1 may differ (rarecity profile report is still UNVERIFIED).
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

## Done: Step 4: Release 1.1.3 via the hub (2026-12-02)
- [x] Scripts and `release.yml` brought to template 0.2.0 on `mc_1211` and `mc_1201`; hub test runs `test.2` green on both.
- [x] Licence set to `All Rights Reserved` (gradle.properties, mods.toml, neoforge.mods.toml) to match `LICENSE`.
- [x] Real `v1.1.3+1.21.1` and `v1.1.3+1.20.1` uploaded to CurseForge (accepted the `+`; 1.21.1 under review, 1.20.1 malware scan).
- [x] Test pre-releases and tags deleted. Hub `publish` job failed at Modrinth (empty `modrinth_id` is not skipped, `400 invalid_input`); CurseForge was already done.
- Open: Chris sets the CurseForge Relations tab by hand (Create, The Lost Cities); Chris creates the Modrinth project, then `modrinth_id` goes into the hub's `mods/createcities.yml`.

## Later (Chris, 2026-12-02)
- A Create: Lost Cities Subways version for each Lost Cities version and each loader (today only NeoForge 1.21.1 and Forge 1.20.1; `mc_1182` and `mc_1192` branches exist).
- Train-ready ramps (PLAN.md), slope seen from the side, LCMT compatibility pack and 1.20.1 in-game checks.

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
