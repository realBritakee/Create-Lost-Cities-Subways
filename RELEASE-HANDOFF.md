# Release handoff: how this project is published

Written 2026-12-02. Read this together with `TASKS.md` and `PLAN.md` ("Release") before touching release files.
Nothing is published until Chris says OK on the final tag.

## The system this project releases through
- **Template**: `G:\Projects\Minecraft\release-template` (GitHub `realBritakee/release-template`, private).
  Its `CLAUDE.md` and `README.md` explain everything; its `TASKS.md` ("Version 2") has the build state.
- **Hub**: `G:\Projects\Minecraft\mc-publish` (GitHub `realBritakee/mc-publish`). It holds the CurseForge and
  Modrinth tokens and uploads the jars. This repository never holds those tokens.
- This mod's hub file: `mods/createcities.yml` in the hub (slug `createcities`, CurseForge ID `1585303`,
  Modrinth ID still empty, so Modrinth is skipped until a project exists).
- State on 2026-12-02: hub commits `34104f1` and `e66ce2b` and template commit `cbc6267` are LOCAL ONLY, not pushed.
  The old hub workflow on GitHub still uses the manual tag-prefix flow.

## What this repository has to do
1. Copy `.github/workflows/release.yml` and the scripts `hub-release-info.sh`, `read-changelog.sh`,
   `make-dist.sh`, `release-info.sh` (folder `.github/scripts/`) from the template. Copy `tests/test-hub-release.sh`
   and `tests/test-release-info.sh` too. Set in `release.yml`: `HUB_SLUG: "createcities"`,
   `PROJECT_NAME: "Create: Lost Cities Subways"`, `JAVA_VERSION` to the project's Java (21 here).
2. Add to `gradle.properties` (the template reads them for `dist/targets.json`):
   - `mod_loader=forge` on `mc_1201`, `mod_loader=neoforge` on `mc_1211`
   - `minecraft_version` exists already (1.20.1 and 1.21.1); it becomes the tag suffix, so keep it exactly like that
   - `required_dependencies=` project slugs of Create and Lost Cities on CurseForge/Modrinth. UNVERIFIED: the
     exact slugs (check the two project pages; do not guess). Both are required by `mods.toml`.
3. Chris adds the repository secret `HUB_TOKEN` on GitHub (fine-grained token, write access to the hub's
   contents only). Never write it into a file or chat.
4. Release notes come from `CHANGELOG.md`: the section `## [<version>]`, else `## [Unreleased]`, else commits since
   the last tag. Move the finished entry to `## [1.1.3]` before the release.
5. First run: "Run workflow" with kind `test` (builds and checks, uploads nothing), then look at the hub release
   and the hub "Publish" run. Only then a real release.

## Open problems found while preparing this note (decide before the first run)
- **Two branches, two jars: DECIDED (Chris, 2026-12-02): each branch releases on its own, MrCrayfish style.**
  `mc_1201` (Forge 1.20.1, now 1.1.3) and `mc_1211` (NeoForge 1.21.1, now 1.1.2) each run `release.yml` for
  themselves. Tags end with `+<minecraft_version>`: `v1.1.3+1.20.1` in this repository, `createcities-v1.1.3+1.20.1`
  in the hub, so the two branches never collide and each keeps its own `mod_version` and `CHANGELOG.md`.
  The template (`hub-release-info.sh`) and the hub (`hub-tag.sh`) already know the suffix (tests green, hub change
  not committed yet). Each branch needs its own copy of `release.yml` and the scripts, so copy them to both.
  Not handled: the hub README table shows only the newest release per mod, not one row per Minecraft version.
- **`org.gradle.java.home=C:/Program Files/Java/...` in `gradle.properties`** is a Windows path and breaks the
  build on the GitHub runner. It must be removed or overridden for CI.
- **Task `copyToUnifiedMods`** copies outside the project; locally it is skipped with `-x copyToUnifiedMods`.
  It may fail on the runner. Check the build task and exclude it in CI.
- **Modrinth** has no project yet: run the hub's "Create Modrinth project" workflow, put the new ID into
  `mods/createcities.yml`, and only then will uploads go to Modrinth.
- The CurseForge page is made by hand (no API); ID `1585303` is taken from the old hub files.

## Not verified yet (from the template and hub)
A real Actions run of `release.yml` and the hub `publish.yml`; a fine-grained token creating a release in another
repository; mc-publish reading game versions, loaders and dependencies from `targets.json`.
Label anything from this list "unverified" in `TASKS.md` until a `-test.1` run proves it.
