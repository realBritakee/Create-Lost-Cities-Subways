# TASKS

Status: branch `multi`, Step 2 in progress: `common/` + `targets/neoforge-1.21.1` built and committed; next `mc_1201` -> `targets/forge-1.20.1`
Task: Ports to more Minecraft versions and loaders (see PLAN.md for the target table). 1.1.3 is released on `mc_1211` and `mc_1201`.
Updated: 2026-12-03
Mode: "build all first, test at the end": each port stays "built, untested" until tested in game.

## Current step: Step 2, shared layout (design only, no code yet)
Done when: Chris approves the layout in PLAN.md "Shared layout" (one branch `multi` with `common/` plus `targets/`, or keep one branch per version). Then Step 2 moves `mc_1211` into the new layout with identical data and green tests.
- [x] Step 1 closed (research below, proof in PLAN.md "Step 1 findings" and "Second batch").
- [x] Chris approved the layout (2026-12-03): branch `multi`, `common/` + `targets/`, one release with all jars.
- [x] Built (uncommitted) on branch `multi`: `common/` (data, `TrackShapeFix`, `LcmtFileNames`, all tests), `targets/neoforge-1.21.1/` (loader Java, mod descriptors, pack metadata, its own `gradle.properties`), root `settings.gradle` includes both. Files moved with `git mv`.
  Proof: `gradlew :common:test :targets:neoforge-1.21.1:build` green (Java 21 JDK); 57 tests, 0 failures; the new jar has the same 88 files with identical hashes as the jar built from `mc_1211` before the move.
- [x] Built (BUILT, untested in game): `targets/forge-1.20.1` from `mc_1201` (5 Forge Java files, `mods.toml`, pack formats 15, the 4 palettes with `powered=false` / `structure_void` as per-target overlay; ForgeGradle 6, Java 17). Root `settings.gradle` includes it, root `org.gradle.configuration-cache` is now `false` (ForgeGradle does not support it).
  Proof: `gradlew :common:test :targets:forge-1.20.1:build` green; the jar holds the same 76 data files as `mc_1201` with identical content (line endings aside), 8 classes. Not run in game: UNVERIFIED. Not copied: `ChunkCleanupListener` (not in `mc_1201`) and the stray `neoforge.mods.toml` (`lowcodefml`, 1.0.0) from `mc_1201`.
- [ ] Next sub-step: Step 2 is complete after this; next is Step 3 (NeoForge 26.x). Open a new chat and type "continue".
- Known gap: `release.yml` and `make-dist.sh` still expect one jar in `build/libs` at the root; `multi` is not releasable until Step 7 adapts them (`mc_1211` and `mc_1201` still release as before).
- Jar build uses the root `org.gradle.java.home` (jdk-21.0.11, may not exist): run with `-Dorg.gradle.java.home="C:/Program Files/Java/jdk-21.0.12.1"` and `CI=1` (skips `copyToUnifiedMods`).

## Step 1 (closed): research from the real jars
Done when: PLAN.md "Risks" lists, for every row of the target table, what the jars show (track block ids, `shape=ae/aw`, trains present, Lost Cities parts format, loader events, one jar or several per Minecraft version).
- [x] Chris downloaded 10 jars (Create Fabric 1.20.1, Create Fly 1.21.8 and 26.3, Adapted 26.3, Create Forge 1.18.2/1.19.2, Lost Cities Fabric 1.20.1/1.21.8/26.3, NeoForge 26.3).
- [x] Read the jars (read-only, no extraction), findings are in PLAN.md "Step 1 findings". Proof: all six Create jars have trains and the same track shapes; Lost Cities part names are identical across versions.
- [x] Second batch of 13 jars read (Lost Cities Forge 1.18/1.19, NeoForge 26.1.2/26.2, Fabric 26.2, Fabric 1.21.9-1.21.11; Create Fly 1.21.10/1.21.11/26.1.2/26.2; Adapted 26.1.2/26.2). Proof: PLAN.md "Second batch"; part format identical, trains in all Create jars.
- [x] Fabric 26.1.2 dropped: no Lost Cities Fabric build on CurseForge (Chris's filter screenshot).
- [ ] Open for the port steps: Fabric chunk listener without Forge events, Forge 1.18/1.19 exact Minecraft range, branch names (Step 2).
- [ ] Decide the branch names (loader in the name where one Minecraft version has two loaders).

## Next steps (from PLAN.md)
- [ ] Step 2: shared layout for data and per-loader Java, without breaking `mc_1211` and `mc_1201`
- [ ] Step 3: NeoForge 26.x
- [ ] Step 4: Fabric (26.2, 26.3, 1.21.8, 1.21.10, 1.21.11, 1.20.1)
- [ ] Step 5: Forge 1.19.2 (`mc_1192`)
- [ ] Step 6: Forge 1.18.2 (`mc_1182`)
- [ ] Step 7: test all in game, README version table, CHANGELOG, descriptions with the download notes, release

## Open by hand (Chris)
- CurseForge Relations tab (Create, The Lost Cities required). Modrinth ID is `WxbltRme`.
- Descriptions need notes: Create: Adapted (download on CurseForge, like TACZ Reforged), Create Fly, and the unofficial Lost Cities Fabric port.

## UNVERIFIED
- Whether hub matrix values (version, dependencies per jar) reach `mc-publish` on a real upload.
- Everything in PLAN.md "Risks and unknowns".

## Decisions
- Targets: Forge 1.18.2 and 1.19.2; NeoForge 26.1.2, 26.2, 26.3; Fabric 1.20.1, 1.21.8, 1.21.10, 1.21.11, 26.2, 26.3. Dropped: Fabric 1.19.2, 1.18.2, 1.21.1 (Chris, 2026-12-03) and Fabric 26.1.2 (no Lost Cities Fabric build).
- Order: 26.x first, then the other Fabric versions, then 1.19.2, then 1.18.2.
- Train-ready ramps and new features are not part of this task. Known limitation from 1.1.3 stays documented.

## Done
- Hotfix 1.1.3 (Steps 1 to 5): ramps rebuilt, cave_air fix, mirrored slope fix, LCMT file fix, released on CurseForge for 1.21.1 and 1.20.1 (2026-12-02); release chain re-proven with the hub (2026-12-03). Details are in CHANGELOG.md and git history.
