<p align="center">
<img src="https://img.shields.io/badge/Forge-1.18.2_|_1.19.2_|_1.20.1-df8c4a?style=for-the-badge&labelColor=1e2a3a" alt="Forge">
<img src="https://img.shields.io/badge/Fabric-1.20.1_|_1.21.8_to_1.21.11_|_26.2_|_26.3-dbd0b4?style=for-the-badge&labelColor=38342a" alt="Fabric">
<img src="https://img.shields.io/badge/NeoForge-1.21.1_|_26.1.2_|_26.2_|_26.3-d7742f?style=for-the-badge&labelColor=3a2418" alt="NeoForge">
</p>

<p align="center">
<a href="https://www.curseforge.com/minecraft/mc-mods/create"><img src="https://img.shields.io/badge/Requires-Create-2d2d2d?style=for-the-badge&labelColor=dddddd" alt="Requires Create"></a>
<a href="https://www.curseforge.com/minecraft/mc-mods/the-lost-cities"><img src="https://img.shields.io/badge/Requires-The_Lost_Cities-2d2d2d?style=for-the-badge&labelColor=dddddd" alt="Requires The Lost Cities"></a>
<a href="https://github.com/realBritakee/Create-Lost-Cities-Subways"><img src="https://img.shields.io/badge/Source-GitHub-2d2d2d?style=for-the-badge&logo=github&logoColor=181717&labelColor=dddddd" alt="Source"></a>
<a href="https://github.com/realBritakee/Create-Lost-Cities-Subways/issues"><img src="https://img.shields.io/badge/Report-Bugs-2d2d2d?style=for-the-badge&logo=github&logoColor=181717&labelColor=dddddd" alt="Report bugs"></a>
<a href="https://www.curseforge.com/minecraft/mc-mods/create-lost-cities-subways"><img src="https://img.shields.io/curseforge/dt/1585303?label=&color=2d2d2d&labelColor=dddddd&style=for-the-badge&logo=curseforge&logoColor=f16436" alt="CurseForge downloads"></a>
<a href="https://modrinth.com/mod/create-lost-cities-subways"><img src="https://img.shields.io/modrinth/dt/WxbltRme?label=&color=2d2d2d&labelColor=dddddd&style=for-the-badge&logo=modrinth&logoColor=1bd96a" alt="Modrinth downloads"></a>
</p>

<p align="center">
<a href="https://www.curseforge.com/minecraft/mc-mods/dungeonconfig"><img src="https://img.shields.io/badge/Optional-Dungeon_Config-2d2d2d?style=for-the-badge&labelColor=dddddd" alt="Optional: Dungeon Config"></a>
<a href="https://modrinth.com/mod/almanac"><img src="https://img.shields.io/badge/Optional-Almanac-2d2d2d?style=for-the-badge&labelColor=dddddd" alt="Optional: Almanac"></a>
</p>

## About

Adds Create subway tunnels to The Lost Cities. The small vanilla minecart railways under the city are replaced by wide 16x16 tunnels with Create tracks, and ramps lead down from the surface. It also gives modpack makers a profile autoloader, a custom spawn point and a ghost block cleanup for Lost Cities worlds.

**Please report bugs with this project to Britakee.** Use the [issues tab](https://github.com/realBritakee/Create-Lost-Cities-Subways/issues).

## Gallery

<table align="center">
<tr>
<td align="center" valign="bottom"><img src="docs/items/top-view.png" alt="Top view" height="200"><br><b>Top view</b></td>
<td align="center" valign="bottom"><img src="docs/items/underground-subway.png" alt="Underground subway" height="200"><br><b>Underground subway</b></td>
</tr>
</table>

## Features

- **Create subway tunnels:** 16x16 tunnels with walls, floor, roof, lights and `create:track` rails replace the vanilla railways.
- **Ramps:** two ramp parts (6 and 12 blocks deep) connect the surface with the tunnels, also when Lost Cities mirrors them. Create trains cannot ride the ramps yet; they are walkable. Train-ready ramps are planned.
- **Profile autoloader:** new worlds load a chosen Lost Cities profile by themselves, so players do not pick it in the world creation menu.
- **Custom spawn:** set the dimension, coordinates and facing direction where players spawn in a new world.
- **Ghost block cleanup:** removes ghost block entities left by Lost Cities carving, which reduces log spam and lag.
- **Lost Cities Modern Tweaks:** a built-in compatibility pack is used when that mod is installed.
- **Settings:** switch the autoloader and the custom spawn on or off and change their values. With Dungeon Config or Almanac they show in the Dungeon Configs menu; otherwise edit `config/create_cities_subways-common.toml`.

## Installation

- Download the jar for your Minecraft version and loader and place it in your `mods` folder.
- Install Create and The Lost Cities for the same version (see the table for the exact builds).
- Start the game once, then change the settings if you want.

### Supported versions

| Minecraft | Loader | Needs |
|---|---|---|
| 26.3 | NeoForge | Create: Adapted, The Lost Cities |
| 26.2 | NeoForge | Create: Adapted, The Lost Cities |
| 26.1.2 | NeoForge | Create: Adapted, The Lost Cities |
| 26.3 | Fabric | Create Fly, The Lost Cities (unofficial Fabric port), Forge Config API Port |
| 26.2 | Fabric | Create Fly, The Lost Cities (unofficial Fabric port), Forge Config API Port |
| 1.21.11 | Fabric | Create Fly, The Lost Cities (unofficial Fabric port) |
| 1.21.10 | Fabric | Create Fly, The Lost Cities (unofficial Fabric port) |
| 1.21.8 | Fabric | Create Fly, The Lost Cities (unofficial Fabric port) |
| 1.21.1 | NeoForge | Create, The Lost Cities |
| 1.20.1 | Forge | Create, The Lost Cities |
| 1.20.1 | Fabric | Create (Fabric), The Lost Cities (unofficial Fabric port) |
| 1.19.2 | Forge | Create, The Lost Cities |
| 1.18.2 | Forge | Create, The Lost Cities |

Jar names are `create-lost-cities-subways-<minecraft>-<version>.jar` for Forge and NeoForge and `create-lost-cities-subways-fabric-<minecraft>-<version>.jar` for Fabric. Played in game without chunk errors: NeoForge 1.21.1 and 26.3, Forge 1.18.2, 1.19.2 and 1.20.1, Fabric 1.20.1 and 26.3. The other jars are built and checked by tests but not played yet.

### Where to get the required mods

Not every Create or Lost Cities build for these versions is on both sites.

- **Create** (Forge 1.18.2, 1.19.2, 1.20.1, NeoForge 1.21.1, Fabric 1.20.1): the official [Create](https://www.curseforge.com/minecraft/mc-mods/create) on CurseForge or [Modrinth](https://modrinth.com/mod/create). Take the file for your Minecraft version and loader.
- **Create Fly** (Fabric 1.21.8 and newer): the Fabric port of Create for newer versions, on [CurseForge](https://www.curseforge.com/minecraft/mc-mods/create-fly) and [Modrinth](https://modrinth.com/mod/create-fly). Use it instead of Create.
- **Create: Adapted** (NeoForge 26.1.2, 26.2, 26.3): download it on [CurseForge](https://www.curseforge.com/minecraft/mc-mods/create-adapted). It does not run alone: download the Create 1.21.1 jar (6.0.10) from the official Create page and put it into `config/create-adapted/external-assets`, **not** into `mods`, as the Create: Adapted page describes.
- **The Lost Cities** (Forge, NeoForge): [CurseForge](https://www.curseforge.com/minecraft/mc-mods/the-lost-cities) or [Modrinth](https://modrinth.com/mod/the-lost-cities). The 26.x NeoForge builds are in the Files tab on CurseForge.
- **The Lost Cities for Fabric** (unofficial port, not by McJty): [CurseForge](https://www.curseforge.com/minecraft/mc-mods/lostcities-fabric) or [Modrinth](https://modrinth.com/project/tsxv5KHT). For 26.2 and 26.3 take the file from the CurseForge Files tab. It needs Fabric API and [Forge Config API Port](https://www.curseforge.com/minecraft/mc-mods/forge-config-api-port).

## Optional compatibility

Neither mod is required. [Dungeon Config](https://www.curseforge.com/minecraft/mc-mods/dungeonconfig) or [Almanac](https://modrinth.com/mod/almanac) adds a settings menu for Create: Lost Cities Subways (Dungeon Configs, under "Create: Lost Cities Subways"). Without them, edit `config/create_cities_subways-common.toml`.

## Building from source

The code is split into `common/` (all data and shared code, with the tests) and one folder per jar in `targets/`. NeoForge and Forge targets build in the root Gradle, the Fabric targets in their own Gradle build in `fabric/` (Fabric Loom needs a newer Gradle than ForgeGradle).

```bash
git clone https://github.com/realBritakee/Create-Lost-Cities-Subways.git
cd Create-Lost-Cities-Subways
./gradlew --no-parallel build
./fabric/gradlew -p fabric build
```

Each jar is written to `targets/<loader>-<minecraft>/build/libs`. Use JDK 21 for the first command (it finds the Java 17 and 25 toolchains) and JDK 25 for the Fabric build.

## License

All rights reserved. You may use the mod for free, for personal use and in modpacks, and no credit is needed. Ask Britakee Studios for written permission before you modify it or publish it on its own as a new project.
