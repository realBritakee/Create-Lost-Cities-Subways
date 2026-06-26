# Create: Lost Cities Subways

![Banner](https://cdn.modrinth.com/data/PROJECTID/images/YOURIMAGE.png)

---

<div align="center">

[![Discord](https://img.shields.io/badge/DISCORD-SERVER-F16436?labelColor=2d2d2d&logo=discord&logoColor=white&style=flat-square)](https://discord.gg/gCRv62araB) &nbsp; [![CurseForge](https://img.shields.io/badge/CURSEFORGE-PROJECTS-F16436?labelColor=2d2d2d&logo=curseforge&logoColor=white&style=flat-square)](https://www.curseforge.com/members/britakee/projects) &nbsp; [![GitHub](https://img.shields.io/badge/GITHUB-SOURCE-F16436?labelColor=2d2d2d&logo=github&logoColor=white&style=flat-square)](https://github.com/realBritakee/Workspace)

<br>

[![Ko-fi](https://ko-fi.com/img/githubbutton_sm.svg)](https://ko-fi.com/britakeestudio)

</div>

---

**Overhauls Lost Cities underground railways with Create tracks and provides powerful autoloader & spawning utilities.**

> Supports **NeoForge** | **Forge** — Minecraft **1.21.1 & 1.20.1**

---

Create: Lost Cities Subways is a powerful utility and integration mod designed specifically for modpack developers building around *The Lost Cities* and *Create*.

First, it fundamentally transforms the underground landscape by replacing tiny vanilla minecart tunnels with massive, functional 16x16 subway tunnels explicitly designed for your *Create* trains.

Secondly, it serves as a robust background utility: it includes an Autoloader to force default profile selection, a custom player spawn director, and a background cleanup script to fix Lost Cities ghost block entities.

---

![Structures](https://raw.githubusercontent.com/realBritakee/mc-publish/main/images/Structures.png)

- **Massive Create Tunnels** — Vanilla minecart railways are fully replaced with custom 16x16 subway tunnels, complete with integrated `create:track` rails.
- **Profile Autoloader** — Automatically forces The Lost Cities to load a specific configuration profile (bypassing the need for players to manually configure world creation settings).
- **Custom Spawn Director** — Allows modpack makers to explicitly define the exact dimension, coordinates, and facing direction where players will spawn upon world creation.
- **Ghost Block Cleanup** — Includes a background `ChunkCleanupListener` that actively hunts down and removes ghost block entities caused by Lost Cities' `structure_void` carving, significantly reducing log spam and lag.

---

![Features](https://raw.githubusercontent.com/realBritakee/mc-publish/main/images/Features.png)

- **Modpack Ready** — Built specifically to give modpack makers fine-grained control over how their Lost Cities worlds are initialized.
- **Built-in Datapack** — Railway replacements are handled natively via a built-in `createcities` resource/datapack.

---

![Data Packs](https://raw.githubusercontent.com/realBritakee/mc-publish/main/images/Data%20Packs.png)

Create: Lost Cities Subways features a dedicated configuration file at `config/create_cities_subways-common.toml` where you can configure the Profile Autoloader, set the custom player spawn dimension/coordinates, and toggle the autoloader functionality.

📄 Full documentation: **[GUIDE.md](GUIDE.md)**

---

![Dependencies](https://raw.githubusercontent.com/realBritakee/mc-publish/main/images/Dependencies.png)

### Required
| Mod | Version | Why |
|-----|---------|-----|
| [Create](https://modrinth.com/mod/create) | `1.20+` | Required for train tracks and blocks. |
| [The Lost Cities](https://modrinth.com/mod/the-lost-cities) | `1.20+` | The core framework being integrated. |

---

![Modpacks](https://raw.githubusercontent.com/realBritakee/mc-publish/main/images/Modpacks.png)

Feel free to include this mod in modpacks. **No special permission needed.**

A credit link back to this page is appreciated but not required.

---

![Support](https://raw.githubusercontent.com/realBritakee/mc-publish/main/images/Support.png)

The fastest way to reach me is the Discord server.

- 💬 [Discord](https://discord.gg/gCRv62araB)
- 🐛 [GitHub / Issue Tracker](https://github.com/realBritakee/Workspace/issues)
- ☕ [Ko-fi](https://ko-fi.com/britakeestudio)

---
