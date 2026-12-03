# Create: Lost Cities Subways

![Banner](https://raw.githubusercontent.com/realBritakee/mc-publish/main/images/Overview.png)

---

<div align="center">

[![Discord](https://img.shields.io/badge/DISCORD-SERVER-F16436?labelColor=2d2d2d&logo=discord&logoColor=white&style=flat-square)](https://discord.gg/gCRv62araB) &nbsp; [![CurseForge](https://img.shields.io/badge/CURSEFORGE-PROJECT-F16436?labelColor=2d2d2d&logo=curseforge&logoColor=white&style=flat-square)](https://www.curseforge.com/minecraft/mc-mods/create-lost-cities-subways) &nbsp; [![Modrinth](https://img.shields.io/badge/MODRINTH-PROJECTS-00AF5C?labelColor=2d2d2d&logo=modrinth&logoColor=white&style=flat-square)](https://modrinth.com/user/britakee)

<br>

[![Ko-fi](https://ko-fi.com/img/githubbutton_sm.svg)](https://ko-fi.com/britakeestudio)

</div>

---

**Overhauls Lost Cities underground railways with Create tracks and provides powerful autoloader & spawning utilities.**

> Supports **NeoForge** | **Forge** | **Fabric** - Minecraft **1.18.2 to 26.3** (see the version table below)

---

Create: Lost Cities Subways is a powerful utility and integration mod designed specifically for modpack developers building around *The Lost Cities* and *Create*.

First, it fundamentally transforms the underground landscape by replacing tiny vanilla minecart tunnels with massive, functional 16x16 subway tunnels explicitly designed for your *Create* trains.

Secondly, it serves as a robust background utility: it includes an Autoloader to force default profile selection, a custom player spawn director, and a background cleanup script to fix Lost Cities ghost block entities.

---

![Structures](https://raw.githubusercontent.com/realBritakee/mc-publish/main/images/Structures.png)

- **Massive Create Tunnels** - Vanilla minecart railways are fully replaced with custom 16x16 subway tunnels, complete with integrated `create:track` rails.
- **Profile Autoloader** - Automatically forces The Lost Cities to load a specific configuration profile (bypassing the need for players to manually configure world creation settings).
- **Custom Spawn Director** - Allows modpack makers to explicitly define the exact dimension, coordinates, and facing direction where players will spawn upon world creation.
- **Ghost Block Cleanup** - Includes a background `ChunkCleanupListener` that actively hunts down and removes ghost block entities caused by Lost Cities' `structure_void` carving, significantly reducing log spam and lag.

> **Known limitation:** Create trains cannot ride down the ramps between the surface and the tunnels yet. The ramps are walkable and look complete; making them train-ready is planned.

---

![Features](https://raw.githubusercontent.com/realBritakee/mc-publish/main/images/Features.png)

- **Modpack Ready** - Built specifically to give modpack makers fine-grained control over how their Lost Cities worlds are initialized.
- **Built-in Datapack** - Railway replacements are handled natively via a built-in `createcities` resource/datapack.

---

![Versions](https://raw.githubusercontent.com/realBritakee/mc-publish/main/images/Dependencies.png)

### Supported versions

One release holds one jar per row. Pick the jar for your Minecraft version and loader.

| Minecraft | NeoForge | Forge | Fabric |
|-----------|:--------:|:-----:|:------:|
| 26.3      | yes      |       | yes    |
| 26.2      | yes      |       | yes    |
| 26.1.2    | yes      |       |        |
| 1.21.11   |          |       | yes    |
| 1.21.10   |          |       | yes    |
| 1.21.8    |          |       | yes    |
| 1.21.1    | yes      |       |        |
| 1.20.1    |          | yes   | yes    |
| 1.19.2    |          | yes   |        |
| 1.18.2    |          | yes   |        |

> **Status:** 1.21.1 (NeoForge) and 1.20.1 (Forge) were released and played before. The other jars build and pass the data checks but are **not yet tested in game**.

---

![Dependencies](https://raw.githubusercontent.com/realBritakee/mc-publish/main/images/Dependencies.png)

### Required
- [Create](https://modrinth.com/mod/create) - Required for train tracks and blocks. On some newer versions Create comes as a separate build (for example Create Fly or Create: Adapted); use the one that matches your Minecraft version and loader.
- [The Lost Cities](https://modrinth.com/mod/the-lost-cities) - The core framework being integrated. On Fabric it is an unofficial port.
- [Forge Config API Port](https://www.curseforge.com/minecraft/mc-mods/forge-config-api-port) - Fabric 26.x only: the Lost Cities Fabric port needs it.

---

![Development](https://raw.githubusercontent.com/realBritakee/mc-publish/main/images/Development.png)

### Building from Source

The code is split into `common/` (all data and shared code, with the tests) and one folder per jar in `targets/`. NeoForge and Forge targets build in the root Gradle, the Fabric targets in their own Gradle build in `fabric/` (Fabric Loom needs a newer Gradle than ForgeGradle).

```bash
git clone https://github.com/realBritakee/Workspace.git
cd Create-Lost-Cities-Subways
./gradlew --no-parallel build
./fabric/gradlew -p fabric build
```

Each jar is written to `targets/<loader>-<minecraft>/build/libs`. Use JDK 21 for the first command (it finds the Java 17 and 25 toolchains) and JDK 25 for the Fabric build.

---

![Support](https://raw.githubusercontent.com/realBritakee/mc-publish/main/images/Support.png)

The fastest way to reach me is the Discord server.

- 💬 [Discord](https://discord.gg/gCRv62araB)
- 🐛 [Issue Tracker](https://github.com/realBritakee/Workspace/issues)
- ☕ [Ko-fi](https://ko-fi.com/britakeestudio)
