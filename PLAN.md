# PLAN: Create: Lost Cities Subways - ports to more versions and loaders

Updated: 2026-12-03
The hotfix plan for 1.1.3 (finished, released) is in the git history of this file.

## Goal
Players of Create and The Lost Cities get the subway mod on every Minecraft version and loader where
Create with trains and The Lost Cities both exist, from 1.18.2 upward. Each port has the same content as 1.1.3.

## Briefing (confirmed with Chris, 2026-12-03)
1. For whom: players who run Create and The Lost Cities on any of the versions below.
2. Problem: today only NeoForge 1.21.1 and Forge 1.20.1 exist; `mc_1182` and `mc_1192` hold old code without the 1.1.3 fixes.
3. Version 1: one jar per row of the table, same content as 1.1.3 (ramps, parts, part check, release chain).
4. Not building: train-ready ramps, new features.

## Target table (read from CurseForge and Modrinth, 2026-12-03)
| Minecraft | Loader | Create | Lost Cities | Status |
|---|---|---|---|---|
| 1.18.2 | Forge | Create | yes | port from old `mc_1182` |
| 1.19.2 | Forge | Create | yes | port from old `mc_1192` |
| 1.20.1 | Forge | Create | yes | DONE (1.1.3) |
| 1.21.1 | NeoForge | Create | yes | DONE (1.1.3) |
| 26.1.2, 26.2, 26.3 | NeoForge | Create: Adapted | yes | new |
| 26.2, 26.3 | Fabric | Create Fly | yes (Fabric build by McJty) | new (26.1.2 dropped: no Lost Cities Fabric build) |
| 1.21.8 | Fabric | Create Fly | unofficial port by Sunshainy (1.2.0, MIT) | new |
| 1.21.10, 1.21.11 | Fabric | Create Fly | unofficial port by Sunshainy | new |
| 1.20.1 | Fabric | Create Fabric (official fork) | unofficial port by Sunshainy | new; Create train content UNVERIFIED |

Dropped (Chris, 2026-12-03): Fabric 1.21.1 (only the unofficial Create UfoPort exists, one more unofficial port is not worth supporting);
NeoForge 1.21.8-1.21.11 (no Create, no official Lost Cities); Fabric 1.19.2 and 1.18.2 (Create Fabric exists there, Lost Cities Fabric does not);
1.18.1 and older (no Create trains, not checked).
Fabric Lost Cities for 1.20 to 1.21.11 is the unofficial port, its description needs a note like the Create port notes (Chris, 2026-12-03).
Fabric train check (2026-12-03, web only): Create Fabric lists 1.18.2/1.19.2/1.20.1, Create Fly 1.21.8 to 26.3. That both contain trains and
`create:track` with `shape=ae/aw` is UNVERIFIED until step 1 reads the jars.

## Decisions (Chris)
- Create: Adapted is not on Modrinth (UNVERIFIED), Create Fly is not on CurseForge for all versions (UNVERIFIED).
  Like TACZ Reforged: the description says in a note which site to download that Create port from.
- Order: 26.x first (NeoForge, then Fabric), then 1.19.2, then 1.18.2.
- "Build all first, test at the end": each port stays "built, untested" in `TASKS.md` until tested in game.

## Scope
- Data (parts and palettes) is shared. Java (`TrackMirrorListener`, `TrackShapeFix`, autoloader) is per loader.
- Each Minecraft version and loader has its own branch; Fabric and NeoForge on the same version need loader in the name.
- Release chain: the existing `release.yml` and hub (`createcities`), tags `v<version>+<minecraft_version>`.

## Risks and unknowns (all UNVERIFIED until checked)
- Create: Adapted and Create Fly are unofficial ports: are the track block ids and `shape=ae/aw` the same? Checked first, from the real jars.
- Create: Adapted needs the official Create jar in a separate folder; test setup and description note must say so.
- Does one jar cover 26.1.2, 26.2 and 26.3, or does each need its own build?
- Fabric has no NeoForge events: the chunk listener needs another way; fallback is a data-only port without the ramp mirror fix.
- Lost Cities API and parts format on 26.x and on 1.18.2/1.19.2 (older parts format?).
- 1.18.2 and 1.19.2: Java 17 and old Forge; the old branches may not build today.
- Dungeon Config / Almanac: not part of this task (no new features).

## Step 1 findings (jars read 2026-12-03, from `C:\Users\Britakee\Downloads`, nothing run in game)
Read: Create Fly 26.3 and 1.21.8, Create: Adapted 26.3, Create Fabric 1.20.1 (6.0.8.1), Create Forge 1.18.2 and 1.19.2 (0.5.1.i),
Lost Cities NeoForge 26.3, Fabric 26.3 (McJty), Fabric 1.21.8 and 1.20.1 (Sunshainy 1.2.0).
- Trains and track: all six Create jars contain `TrackBlock`, `TrackShape` with the same shapes (`XO, ZO, PD, ND, AE, AW, AN, AS, TE..., CR_*`) and `Train`.
  Blockstates `create:track` use `shape=...,turn=...,waterlogged=...` (checked in Fly 26.3, Fly 1.21.8, Forge 1.19.2/1.18.2, Fabric 1.20.1; Adapted has no blockstate files, its assets are external).
  So the parts' `create:track` entries with `shape=ae/aw` can stay as they are (block ids from the blockstate list; not yet placed in game).
- Mod id is `create` in Create Fly and Create: Adapted too, so our dependency id `create` stays; only the download site differs.
  Package names differ (Fly: `com.zurrtum.create`, others `com.simibubi.create`). Our Java imports no Create class and only uses the id `create:track`
  (grep of `src/main/java`), so the ports do not depend on these packages.
- Lost Cities: all four jars hold the same part names and folders (`data/lostcities/lostcities/parts`, `palettes`, with `rails_down1/2`), the same API classes
  (`LostCityEvent` with `PostGenCityChunkEvent` etc.). Only the tag folder differs: `tags/block` on 26.x, `tags/blocks` on 1.20.1 and 1.21.8.
- One jar per Minecraft version: Create Fly 26.3 needs `minecraft >=26.3 <26.4`, Adapted `[26.3]`, Lost Cities `26.3`, Java >= 25 on 26.x.
  Lost Cities Fabric 1.21.8 is built for `1.21.5-1.21.8` (Java 21), 1.20.1 for `1.20-1.20.1` (Java 17).
  So 26.1.2, 26.2 and 26.3 are probably separate builds (not checked for 26.1.2 and 26.2, no jars read).
- Second batch (read 2026-12-03): Lost Cities Forge 1.18 (5.3.29, Forge >= 40.1.50) and 1.19 (6.2.2, Forge >= 43.1.30), NeoForge 26.1.2 (10.0.8) and 26.2 (11.0.5),
  Fabric 26.2 (11.0.5), Sunshainy Fabric 1.21.9-1.21.11 (1.2.0, Java 21); Create Fly 1.21.10, 1.21.11, 26.1.2, 26.2; Create: Adapted 26.1.2, 26.2.
  - Part format is the same in Lost Cities 1.18, 1.19 and 26.3 (`xsize`, `zsize`, `refpalette`, `slices`), `rails_down1/2` exist everywhere, `LostCityEvent` exists everywhere.
    Our palette files (`name`, `palette` with `char` and `block`) therefore can stay one shared data set.
  - Create Fly and Create: Adapted have trains and `TrackShape` in all four new jars. Every Create build is pinned to one Minecraft version
    (Fly 26.1.2 `>=26.1 <26.2`, 26.2 `>=26.2 <26.3`, 1.21.10 and 1.21.11 separate files; Adapted 26.1.2 `[26.1.2]`, 26.2 `[26.2]`), Java 25 on 26.x, Java 21 on 1.21.x.
    So our jars are one per Minecraft version, too, even if the code is the same.
  - Lost Cities for Fabric 26.1.2 does not exist on CurseForge (Chris's filter check, 2026-12-03; Modrinth not checked): Fabric 26.1.2 is dropped.
  - Sunshainy's 1.21.9-1.21.11 jar covers 1.21.10 and 1.21.11 in one file; the two copies in Downloads are byte-identical (same hash).
- Still UNVERIFIED: loader events for the chunk listener on Fabric (`TrackMirrorListener` uses NeoForge/Forge events), the Forge 1.18/1.19 jar's exact Minecraft range
  (Forge 40 and 43 are 1.18.2 and 1.19.2 by my knowledge, not read from the jar), everything in game.

## Shared layout (Step 2, proposed 2026-12-03, waiting for Chris's OK)
Today: one branch per Minecraft version (`mc_1211`, `mc_1201`), each with its own copy of data and Java; they already differ in 28 files
(build files, pack formats, 4 palette files, listener imports). With about 17 jars this would drift: every ramp fix would need 17 merges.
Facts: the parts and palettes are the same everywhere (Step 1). The Java is 1319 lines; only `TrackShapeFix` and `LcmtFileNames` use no Minecraft or loader class.
The rest uses NeoForge/Forge events, config and `ModList` (and Minecraft names that change between versions, UNVERIFIED for 26.x).
Proposal (one new branch `multi`, cut from `mc_1211`; `mc_1211` and `mc_1201` stay untouched until `multi` builds the same jars):
- `common/`: all data (parts, palettes, packs, pack metadata with placeholders per version), `TrackShapeFix`, `LcmtFileNames`, and the tests (part check, shape fix).
  One place for every ramp fix.
- `targets/<loader>-<minecraft>/`: one small Gradle project per jar with only the loader glue (mod entry, config, chunk and tick listener, `ModList` check).
  Targets that share a Minecraft version and loader family share one source folder where the code compiles unchanged (for example Fabric 1.21.10 and 1.21.11).
- One release per mod version with all jars (hub tag without `+<minecraft>`, as the release template allows); old tags stay.
- Each jar keeps its dependency note per site (Create / Create Fly / Create: Adapted, Lost Cities or its unofficial Fabric port).
- Order inside Step 2: first move `mc_1211` into `common` + `targets/neoforge-1.21.1`, prove the jar is identical in data and tests are green, then `mc_1201`, then the new targets.
- Risk: three build plugins (NeoForge, Fabric Loom, Forge) and Java 17, 21, 25 in one repository; a change on one target must not break the others (CI builds all).
- Alternative if this grows too heavy: keep the branch-per-version model and add a script that copies `common/` data into every branch.

## Steps (progress only in `TASKS.md`)
1. Research: read the real jars of Lost Cities, Create: Adapted and Create Fly (ids, parts format, events). Write the findings and the jar-per-version answer here.
2. Common base: decide the shared layout (data in one place, per-loader Java) without breaking `mc_1211` and `mc_1201`.
3. NeoForge 26.x (one or three jars).
4. Fabric 26.x (one or three jars).
5. Forge 1.19.2 (`mc_1192`).
6. Forge 1.18.2 (`mc_1182`).
7. Test all in game (new worlds, both mirror directions, with and without LCMT), fix, then README version table, CHANGELOG, descriptions with the download notes, release.
