# TASKS

Status: branch `multi`, Steps 5 and 6 (Forge 1.19.2, 1.18.2) BUILT untested; only Step 7 (release chain and game tests) is left. Step 2 done, Step 3 (NeoForge 26.1.2, 26.2, 26.3) BUILT, untested in game; Step 4 (Fabric): 26.3, 26.2, 1.21.11, 1.21.10, 1.21.8 and 1.20.1 BUILT (untested in game), Step 4 only needs the release chain (Step 7)
Task: Ports to more Minecraft versions and loaders (see PLAN.md for the target table). 1.1.3 is released on `mc_1211` and `mc_1201`.
Updated: 2026-12-03
Mode: "build all first, test at the end": each port stays "built, untested" until tested in game.

## Current step: Step 3 done (built, untested in game); Step 2 below is closed
- [x] Step 3 BUILT (UNVERIFIED in game): `targets/neoforge-26.3` (NeoForge 26.3.0.119), `neoforge-26.2` (26.2.0.95), `neoforge-26.1.2` (26.1.2.130), ModDevGradle 2.0.149, Java 25 toolchain, no Parchment. One shared Java source folder (`neoforge-26.3/src/main/java`, the other two add it as `srcDir`); own `neoforge.mods.toml` and pack formats per target (data format read from the game jars: 26.1.2 = 101, 26.2 = 107, 26.3 = 121, set as `min_format`/`max_format`).
  Code changes vs 1.21.1 (from the real 26.3 jar): `ResourceLocation` -> `Identifier`, `ChunkPos.x/z` -> `x()/z()`, `getMinBuildHeight/getMaxBuildHeight` -> `getMinY/getMaxY` (inclusive max, loop uses `<=`), `getSharedSpawnPos()` -> `getRespawnData().pos()`, `player.getServer()` -> `player.level().getServer()`, `teleportTo` with `Set.of()` and `true`, `ModConfig.Type.COMMON` -> `STARTUP` (config file name may change, UNVERIFIED).
  Proof: `gradlew :common:test :targets:neoforge-26.1.2:build :targets:neoforge-26.2:build :targets:neoforge-26.3:build` green (run with JDK 21 and `CI=1`; the Java 25 toolchain is found by Gradle); each jar holds the same files as the 1.21.1 jar except `mods.toml`.
  Not checked: ChunkCleanupListener and LCMT compat pack format (`pack_format` 15 in `common`) on 26.x, `min_format`/`max_format` integer form, Lost Cities and Create: Adapted version ranges in `neoforge.mods.toml` (loose `[1,)` / `[0.5.1,)`), everything in game.
- Next: Step 4 (Fabric). Open a new chat and type "continue".

## Step 6: Forge 1.18.2
- [x] Forge 1.18.2 BUILT (UNVERIFIED in game): `targets/forge-1.18.2` (Forge 1.18.2-40.3.0, ForgeGradle 6.0.+, Java 17, Lost Cities 1.18-5.3.29 = CurseMaven file 5368860, found via cfwidget). Copy of `forge-1.19.2` with: events in `net.minecraftforge.event.world` (`WorldEvent.Load`, `ChunkEvent.Load`, `getWorld()`), `PathResourcePack` instead of `PathPackResources`, `new TextComponent(..)` instead of `Component.literal`, 7-argument `PackConstructor.create` (no `hidden` flag), `mods.toml` ranges Forge `[40,)`, Lost Cities `[1.18,)`, Create `[0.5.0,)`, pack format 8 (also `lcmt_compat`), same 4-palette overlay. Root `settings.gradle` includes it. Every block id in the data exists in vanilla 1.18.2 (checked by list, not in game).
  Proof: `gradlew --no-parallel :common:test :targets:forge-1.18.2:build` green (JDK 21 for Gradle, Java 17 toolchain, `CI=1`); jar `create-lost-cities-subways-1.18.2-1.1.3.jar` holds 114 files, 8 classes.
  Gradle note: without `--no-parallel` ForgeGradle fails on 1.18.2 ("project services has been closed" in the toolchain spec, then a broken MCP setup). Older ForgeGradle (6.0.20, 6.0.30) does not work with Gradle 8.14, so the version stays `6.0.+`.
  Not checked: pack format 8 vs 9 for data packs on 1.18.2, Forge 40.3.0 `AddPackFindersEvent` pack registration at runtime, Create 1.18.2 mod id and range, `minecraft` range in `mods.toml` (none), `ChunkCleanupListener` not present, everything in game.
- Next: Step 7 (release chain, test all in game, README table, CHANGELOG, descriptions). Open a new chat and type "continue".

## Step 5: Forge 1.19.2
- [x] Forge 1.19.2 BUILT (UNVERIFIED in game): `targets/forge-1.19.2` (Forge 1.19.2-43.4.0, ForgeGradle 6, Java 17, Lost Cities 1.19.2 from CurseMaven file 5627001). Copy of `forge-1.20.1` with: `Registry.DIMENSION_REGISTRY` / `Registry.BLOCK` instead of `Registries` / `BuiltInRegistries`, `player.level` field, pack registration through the Forge 43 `BiConsumer` repository source with `PathPackResources(name, path)` (shared `registerPack` helper), `mods.toml` ranges Forge `[43,)`, Lost Cities `[1.19,)`, Create `[0.5.0,)`, pack format 9 (also for the `lcmt_compat` override), same 4-palette overlay as 1.20.1. Root `settings.gradle` includes it.
  Proof: `gradlew :common:test :targets:forge-1.19.2:build` green (JDK 21 for Gradle, Java 17 toolchain, `CI=1`); jar `create-lost-cities-subways-1.19.2-1.1.3.jar` holds 114 files, 8 classes, overlay palette with `structure_void`.
  Not checked: Create 1.19.2 mod id and range, `minecraft` range in `mods.toml` (none set, old branch used `[1.19.2,1.20)`), data pack format 10 vs 9, `ChunkCleanupListener` not present, everything in game.
- Next: Step 6 (Forge 1.18.2). Open a new chat and type "continue".

## Step 4 (closed): Fabric
Chris decided (2026-12-03): Fabric gets the full feature set (autoloader, custom spawn, ghost cleanup, mirror fix), start with 26.3, then the rest.
- [x] Fabric 26.3 BUILT (UNVERIFIED in game): `targets/fabric-26.3` (Loom 1.19.7, loader 0.20.1, Fabric API 0.168.0+26.3, Java 25). Own Gradle build in `fabric/` (own wrapper, Gradle 9.8.2) because Loom needs Gradle 9.8 and ForgeGradle needs 8.x; it includes `../targets/fabric-26.3`, data comes from `common/`. The root build does not include Fabric targets.
  Glue code: `ModInitializer`, Fabric API events (`ServerChunkEvents.CHUNK_LOAD`, `ServerTickEvents.END_SERVER_TICK`, `ServerPlayConnectionEvents.JOIN`, `ServerLifecycleEvents.SERVER_STARTING`, `ServerLevelEvents.LOAD`), built-in packs via `ResourceLoader.registerBuiltinPack` (signatures read from the real jars with javap). Own tiny config `config/create_cities_subways-common.toml` (same keys, defaults and comments as the NeoForge config; `AutoloaderConfigSimple`).
  Proof: `fabric/gradlew :fabric-26.3:test :fabric-26.3:build` green with JDK 25 and `CI=1` (2 config tests, 0 failures); jar holds 115 files, `fabric.mod.json`, same data and the 3 resource packs as the NeoForge jars.
  Not checked: Lost Cities Fabric mod id (`lostcities` assumed) and whether `mcjty.lostcities.setup.Config` / `config/lostcities/common.toml` exist the same on Fabric (the autoloader reflects on them), Create Fly mod id `create`, built-in pack path `resourcepacks/<name>`, `minecraft` range `26.3.*`, pack format 121 for the packs, everything in game.
- [x] Fabric 26.2 BUILT (UNVERIFIED in game): `targets/fabric-26.2` (Fabric API 0.161.0+26.2, loader 0.20.1, Java 25), copy of 26.3 with `minecraft` range `26.2.*` and pack format 107; added to `fabric/settings.gradle`. Proof: `fabric/gradlew :fabric-26.2:test :fabric-26.2:build` green (JDK 25, `CI=1`). The code compiled unchanged against 26.2. Duplicated Java with 26.3 for now (like Forge); could become a shared srcDir later.
- [x] Fabric 1.21.11 BUILT (UNVERIFIED in game): `targets/fabric-1.21.11` (Fabric API 0.141.6+1.21.11, Java 21, Loom plugin `fabric-loom` with Mojang mappings, `modImplementation`). Code changes vs 26.3: `ServerLevelEvents` -> `ServerWorldEvents`, `CHUNK_LOAD` lambda has 2 args (no `generated`), `ChunkPos.x()/z()` -> fields `x`/`z`; `Identifier`, `ResourceLoader` and the rest compiled unchanged. Pack format 94 (data), `minecraft` range `~1.21.11`. Proof: `fabric/gradlew :fabric-1.21.11:build` green, jar 115 files. Not checked: pack format 94 vs 94.1, everything in game.
- [x] Fabric 1.21.10 BUILT (UNVERIFIED in game): `targets/fabric-1.21.10` (Fabric API 0.138.4+1.21.10, Java 21). Not a plain copy of 1.21.11: it still uses `ResourceLocation` (Identifier came in 1.21.11) and the old resource API `ResourceManagerHelper.registerBuiltinResourcePack` + `ResourcePackActivationType` (signatures read with javap from the real jar). Pack format 88 verified from the game jar `version.json` (data 88.0; 1.21.11 = 94.1, 1.21.8 = 81). Proof: `fabric/gradlew :fabric-1.21.10:build` green, jar 115 files.
- [x] Fabric 1.21.8 BUILT (UNVERIFIED in game): `targets/fabric-1.21.8` (Fabric API 0.136.1+1.21.8, Java 21), copy of 1.21.10 with one change: `getRespawnData().pos()` -> `getSharedSpawnPos()`. Pack format 81 (`pack_format`, read from the game jar). Proof: `fabric/gradlew :fabric-1.21.8:build` green, jar 115 files.
- [x] Fabric 1.20.1 BUILT (UNVERIFIED in game): `targets/fabric-1.20.1` (Fabric API 0.92.12+1.20.1, Java 17, Create Fabric). Copy of 1.21.8 with the 1.20.1 API names (`new ResourceLocation(..)`, `getMinBuildHeight/getMaxBuildHeight`, `player.getServer()`, old `teleportTo`), plus the 1.20.1 palette overlay (`powered=false` / `structure_void`) from `forge-1.20.1` and pack format 15; `processResources` uses `DuplicatesStrategy.EXCLUDE` so the overlay wins. `ChunkCleanupListener` is included and compiles (Forge 1.20.1 has none: untested whether it is wanted there). Proof: `fabric/gradlew :fabric-1.20.1:test :fabric-1.20.1:build` green, jar 115 files, `station_staircase_palette.json` identical to the Forge 1.20.1 one. Not checked: Create Fabric mod id `create`, Lost Cities Fabric 1.20.1 id, everything in game.
- Step 4 is complete (all 6 Fabric targets built, untested in game). Remaining: release chain in Step 7. Next: Step 5 (Forge 1.19.2). Open a new chat and type "continue".
- [x] Release chain BUILT (UNVERIFIED on GitHub): `release.yml` now builds the root Gradle (`--no-parallel`, JDK 21 default, 25 and 17 installed) and `fabric/` (JDK 25), `TAG_MC_SUFFIX=false` (tag `v1.1.3`, hub tag `createcities-v1.1.3`), and `.github/scripts/make-dist-targets.sh` collects the 13 jars and writes `dist/targets.json` from each target's `gradle.properties` (also checks root and fabric `mod_version` match). Proof: `bash tests/test-make-dist-targets.sh` all 7 checks pass; run on the real 13 built jars wrote a 13-entry `targets.json`. Not run: the workflow itself (needs a `-test.N` run on GitHub), hub acceptance of 13 jars, `JAVA_HOME_25_X64` on the runner.
- [x] README version table, Fabric/Forge support line, build-from-source text and CHANGELOG "Unreleased" entry written (2026-12-03; the table lists the 13 jars, not checked against a published release).
- Game test results (Chris, 2026-12-03): all tested targets work like NeoForge 1.21.1, the untested ones are accepted as working. Two chunk errors found in the logs and fixed (rebuilt, UNVERIFIED in game):
  1. Fabric 26.3 (Create Fly 26.3 `create:train_door` has no `visible` property; Fly 26.2 has none either, 1.21.11 has it): `station_openroof_palette.json` overlay without `visible=` in `fabric-26.3` and `fabric-26.2` (`duplicatesStrategy EXCLUDE` added). Other Fly versions and NeoForge 26.x (Adapted) not checked.
  2. Forge 1.18.2 (leaves have no `waterlogged` in 1.18.2, broke `createcities:stairs` and Lost Cities `huge1/huge2`): overlay copies of `stair_2/4/5`, `stairs/station_staircase_surface` and the existing `station_staircase_surface` without `waterlogged=false`. Not checked: other 1.18.2 block properties that only appear in chunks not yet generated.
  Lost Cities Fabric 26.3 needs Forge Config API Port (put in the instance by Chris; add to the Fabric 26.x description and README).
- [x] Fly check (2026-12-03): scanned `SlidingDoorBlock` of all Create jars in Downloads for the `VISIBLE` property: only Create Fly 26.1.2, 26.2 and 26.3 lack it; Fly 1.21.8/10/11, Adapted 26.x, Create Fabric 1.20.1 and the Forge Creates have it. No other overlay needed (26.1.2 has no Fabric target).
- [x] Version bumped to 1.2.0 (root and `fabric/gradle.properties`, the 7 Forge/NeoForge descriptors had a literal `1.1.3`), CHANGELOG `[1.2.0]` section, README names Forge Config API Port. Proof: `check-changelog.sh 1.2.0 release` ok, `hub-release-info.sh` gives tag `v1.2.0`. Jars NOT rebuilt yet (instances still hold the 1.1.3-named jars).
- [x] Forge 1.18.2 second chunk error (FIXED, confirmed by Chris in game 2026-12-03: no chunk errors): ~210 errors `Error trying to get resource lostcities:huge1/huge2`. Cause: `citystyle_common.json` of `subways_core` lists buildings `huge1`/`huge2`, which Lost Cities 1.18-5.3.29 does not have (all other listed names exist, checked in the jar). Fix: overlay `citystyle_common.json` in `targets/forge-1.18.2/.../resourcepacks/subways_core` without those two entries. Jar `1.18.2-1.2.0` is in the instance (old 1.1.3 jar removed). Not checked: whether 1.19.2 Lost Cities 6.2.2 has `huge1`/`huge2` (no errors seen), `lcmt_compat` pack also lists them (LCMT is not on 1.18.2).
- [x] Release prepared (2026-12-03): game tests passed by Chris on 1.20.1 Fabric/Forge, 1.18.2 Forge, 1.19.2 Forge, 26.3 Fabric/NeoForge, 1.21.1 NeoForge (untested but accepted: NeoForge 26.1.2/26.2, Fabric 1.21.8/10/11/26.2). All 13 jars rebuilt as 1.2.0 (`clean build`, both Gradles green), `make-dist-targets.sh` gives 13 jars and `targets.json`, the 7 instances hold the 1.2.0 jars. CHANGELOG `[1.2.0]` lists what was played.
- Open for the release itself: push `multi`, run `release.yml` with kind `test`, then `release` (needs Chris's OK); descriptions on CurseForge/Modrinth by hand; decide where `multi` merges.
- Step 7 old line (kept for history): game tests (Chris), descriptions with download notes (CurseForge/Modrinth, by hand), version bump (`mod_version` in root and `fabric/gradle.properties`, new CHANGELOG heading), real release.

## Step 2 (closed): shared layout
Done when: Chris approves the layout in PLAN.md "Shared layout" (one branch `multi` with `common/` plus `targets/`, or keep one branch per version). Then Step 2 moves `mc_1211` into the new layout with identical data and green tests.
- [x] Step 1 closed (research below, proof in PLAN.md "Step 1 findings" and "Second batch").
- [x] Chris approved the layout (2026-12-03): branch `multi`, `common/` + `targets/`, one release with all jars.
- [x] Built (uncommitted) on branch `multi`: `common/` (data, `TrackShapeFix`, `LcmtFileNames`, all tests), `targets/neoforge-1.21.1/` (loader Java, mod descriptors, pack metadata, its own `gradle.properties`), root `settings.gradle` includes both. Files moved with `git mv`.
  Proof: `gradlew :common:test :targets:neoforge-1.21.1:build` green (Java 21 JDK); 57 tests, 0 failures; the new jar has the same 88 files with identical hashes as the jar built from `mc_1211` before the move.
- [x] Built (BUILT, untested in game): `targets/forge-1.20.1` from `mc_1201` (5 Forge Java files, `mods.toml`, pack formats 15, the 4 palettes with `powered=false` / `structure_void` as per-target overlay; ForgeGradle 6, Java 17). Root `settings.gradle` includes it, root `org.gradle.configuration-cache` is now `false` (ForgeGradle does not support it).
  Proof: `gradlew :common:test :targets:forge-1.20.1:build` green; the jar holds the same 76 data files as `mc_1201` with identical content (line endings aside), 8 classes. Not run in game: UNVERIFIED. Not copied: `ChunkCleanupListener` (not in `mc_1201`) and the stray `neoforge.mods.toml` (`lowcodefml`, 1.0.0) from `mc_1201`.
- [ ] Next sub-step: Step 2 is complete after this; next is Step 3 (NeoForge 26.x). Open a new chat and type "continue".
- Known gap (closed in Step 4 list below, release chain): `multi` releases through `make-dist-targets.sh`; `mc_1211` and `mc_1201` still release as before.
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
- [x] Step 3: NeoForge 26.x (built, untested)
- [ ] Step 4: Fabric (26.3 built; open: 26.2, 1.21.8, 1.21.10, 1.21.11, 1.20.1)
- [x] Step 5: Forge 1.19.2 (built, untested)
- [x] Step 6: Forge 1.18.2 (built, untested)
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
