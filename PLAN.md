# PLAN: Create: Lost Cities Subways - hotfix 1.1.3

Updated: 2026-12-02

## Goal
Players of the mod (about 16,700 downloads) get working subway ramps: the track runs from the
surface station down into the tunnel without holes, missing blocks or flooding. The LCMT confusion
and the leftover debug code are cleaned up. Same fix for NeoForge 1.21.1 and Forge 1.20.1.

## Version 1
- Both ramp parts (`rails_down1` = 6 blocks down, `rails_down2` = 12 blocks down) are rebuilt:
  closed floor, walls and roof, water-tight, and continuous Create track on the slope.
- The same fixed ramps are used in the LCMT compatibility pack.
- No more invisible `structure_void` blocks placed into tunnels by the `railmain` setting.
- Dead code removed, build works on this PC.
- An automatic check that fails when a part uses a block that is missing in its palette, or when a
  ramp has no continuous track. It runs with one command and is not part of the released jar.
- Release 1.1.3 for both versions with changelog.

## Out of scope
- The new standalone subway mod (planned separately afterwards).
- Smooth curved slopes (Create "bezier" track that needs Java code) - belongs to the new mod.
- brita-cities, new station designs, sewers.
- Removing the autoloader or spawn director (players may rely on them).
- Uploading to CurseForge/Modrinth and changing the CurseForge "Relations" tab (Chris does that).

## Assumptions
- The ramp keeps the Lost Cities geometry: 1 block up per block forward, like the original
  minecart ramps (Lost Cities fixes the height difference per chunk at 6 or 12 blocks).
- Create's straight slope track (`shape=ae/aw`) is used on the slope; the look of the tunnel
  (quartz, glass roof) stays close to the current style.
- Version number 1.1.3 for both loaders.
- Testing happens in the instances `Create Cities 1.21.1` and `Create Cities 1.20.1` with a new
  world; the mod jar there is replaced only after asking and only when the game is closed.

## Technical decisions
- Ramp parts stay data files (no Java) so the hotfix stays small and safe.
- The part check is a JUnit test under `src/test` (test-only dependency, never in the jar), run with
  `gradlew test`. It reads every part and palette JSON of both packs.
- `railmain` is pointed at a palette entry with a real block that blends into the tunnel floor,
  so Lost Cities no longer writes `structure_void` into the world.
- `org.gradle.java.home` in `gradle.properties` points to an existing JDK 21 (`jdk-21.0.12.1`).
- Unused classes removed: `AutoloaderConfig`, `AutoloaderConfigNew`, `ConfigFileWatcher`,
  `DimensionManager`, and the editor lock file `.LCKLostCitiesAutoloaderMod.java~`.
- `ChunkCleanupListener` keeps working but logs a failure once instead of hiding it.
- 1.21.1 (`mc_1211`) is fixed first, then the same data changes go to `mc_1201`.

## Risks and unknowns
- UNVERIFIED: whether a Create train drives over the hard kink between flat track and slope
  track (Create normally wants a curved transition). Tested first, in Step 2. If trains derail or
  stop, the ramp stays walkable and visually complete, and train-ready ramps move to the new mod.
- UNVERIFIED: whether Lost Cities' mirroring (ramps facing east) turns `ae` into `aw` correctly
  for Create track. Tested in both directions.
- UNVERIFIED: the "rarecity profile does not work" report on 1.20.1 - checked in Step 5, fixed only
  if it is small.
- The railway parts come from DeceasedCraft (DCTweaks). Permission and the LICENSE/MIT mismatch are
  Chris's decision; the rebuilt ramps are new work.

## Next version: train-ready ramps (planned 2026-12-02, after 1.1.3)
Why: in 1.1.3 the ramps are walkable but Create trains cannot ride them (1:1 steps are too steep and the
flat and slope track are not connected). Chris connected the track by hand with Create's track tool and got
a working ramp, but the roof was in the way and the floor under the round curve was empty.
What we learned (read from the saved world, New World 12, 2026-12-02):
- A Create curve is stored in the two end track blocks (`Connections`: Starts, Normals, Axes, Positions, Material, Primary)
  plus invisible `create:fake_track` helper blocks along the curve. Example: 13 blocks long, rising 7.
- A code step could write the same data when a ramp generates (Java, NeoForge and Forge).
Plan (to be refined with Chris before building):
- New ramp geometry around one gentle curve (about 13 blocks for 6 up, a longer one for 12 up): floor filled
  under the curve, roof and walls following it with train headroom, closed and water-tight like 1.1.3.
- Java places the track connection and the helper blocks after the chunk is generated (the same queue as
  `TrackMirrorListener`, never inside the chunk load event: that deadlocked world loading).
- Mirrored ramps must work too. Tests: part check, a unit test for the curve data, a real train ride in game.
- Risks: Create's internal classes differ per version (1.21.1 and 1.20.1); the 12-block ramp may need two curves.
- Alternative: leave it to the new standalone subway mod (the original plan).

## Release (how `fallout-gunpack` does it, to be copied for this mod)
- A GitHub Actions workflow `release.yml` builds all jars and uploads them with `mc-publish` to CurseForge,
  Modrinth and the GitHub release; the tag decides release, beta or alpha.
- README has a version table, CHANGELOG follows Keep a Changelog, uploads share one naming scheme.
- Chris checks both sites and says OK before the tag is pushed. Nothing is published without that OK.

## Steps
Progress is not tracked here, only in `TASKS.md`.

### Step 1: Automatic part check
- Goal: `gradlew test` checks all parts and palettes; it fails today on the two ramps.
- Done when: the test runs with one command and reports exactly the broken ramps.

### Step 2: Rebuild the 6-block ramp (rails_down1)
- Goal: new `rails_down1` with closed tunnel and slope track, in core and LCMT pack.
- Done when: the check passes for it, and in a new 1.21.1 world the ramp shows continuous track,
  no holes, no water, in both directions; a train test result is written down.

### Step 3: Rebuild the 12-block ramp (rails_down2)
- Goal: same for `rails_down2`.
- Done when: the check passes for all parts, and in-game the full descent surface -> tunnel looks
  complete in both directions.

### Step 4: railmain fix and code cleanup
- Goal: no `structure_void` written into tunnels, dead code gone, build works on this PC.
- Done when: `gradlew build` and `gradlew test` pass, and a tunnel with fewer than 3 rails shows no
  invisible blocks in-game.

### Step 5: Port to 1.20.1 and release prep
- Goal: same fixes on `mc_1201`, version 1.1.3 on both branches, changelog written.
- Done when: both jars build, both instances generate the fixed ramps, and Chris has a short note
  for the CurseForge "Relations" change (LCMT -> optional).
