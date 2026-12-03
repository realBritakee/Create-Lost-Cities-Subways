<!--
Project page text for CurseForge (HTML). Modrinth uses Description-Modrinth.md.
CurseForge: description editor, WYSIWYG mode, click the </> button, paste this file, click </> again.
Differences to Description-Modrinth.md: the Almanac and dependency links.
-->
<p style="text-align:center" align="center">
<img src="https://img.shields.io/badge/Forge-1.18.2_|_1.19.2_|_1.20.1-df8c4a?style=for-the-badge&labelColor=1e2a3a" alt="Forge">
<img src="https://img.shields.io/badge/Fabric-1.20.1_|_1.21.8_to_1.21.11_|_26.2_|_26.3-dbd0b4?style=for-the-badge&labelColor=38342a" alt="Fabric">
<img src="https://img.shields.io/badge/NeoForge-1.21.1_|_26.1.2_|_26.2_|_26.3-d7742f?style=for-the-badge&labelColor=3a2418" alt="NeoForge">
</p>

<p style="text-align:center" align="center">
<a href="https://www.curseforge.com/minecraft/mc-mods/create"><img src="https://img.shields.io/badge/Requires-Create-2d2d2d?style=for-the-badge&labelColor=dddddd" alt="Requires Create"></a>
<a href="https://www.curseforge.com/minecraft/mc-mods/the-lost-cities"><img src="https://img.shields.io/badge/Requires-The_Lost_Cities-2d2d2d?style=for-the-badge&labelColor=dddddd" alt="Requires The Lost Cities"></a>
<a href="https://github.com/realBritakee/Create-Lost-Cities-Subways"><img src="https://img.shields.io/badge/Source-GitHub-2d2d2d?style=for-the-badge&logo=github&logoColor=181717&labelColor=dddddd" alt="Source"></a>
<a href="https://github.com/realBritakee/Create-Lost-Cities-Subways/issues"><img src="https://img.shields.io/badge/Report-Bugs-2d2d2d?style=for-the-badge&logo=github&logoColor=181717&labelColor=dddddd" alt="Report bugs"></a>
<a href="https://www.curseforge.com/minecraft/mc-mods/create-lost-cities-subways"><img src="https://img.shields.io/curseforge/dt/1585303?label=&color=2d2d2d&labelColor=dddddd&style=for-the-badge&logo=curseforge&logoColor=f16436" alt="CurseForge downloads"></a>
<a href="https://modrinth.com/mod/create-lost-cities-subways"><img src="https://img.shields.io/modrinth/dt/WxbltRme?label=&color=2d2d2d&labelColor=dddddd&style=for-the-badge&logo=modrinth&logoColor=1bd96a" alt="Modrinth downloads"></a>
</p>

<p style="text-align:center" align="center">
<a href="https://www.curseforge.com/minecraft/mc-mods/dungeonconfig"><img src="https://img.shields.io/badge/Optional-Dungeon_Config-2d2d2d?style=for-the-badge&labelColor=dddddd" alt="Optional: Dungeon Config"></a>
<a href="https://www.curseforge.com/minecraft/mc-mods/almanac-lib"><img src="https://img.shields.io/badge/Optional-Almanac-2d2d2d?style=for-the-badge&labelColor=dddddd" alt="Optional: Almanac"></a>
</p>

<h3>About</h3>
<p>Adds Create subway tunnels to The Lost Cities. The small vanilla minecart railways under the city are replaced by wide 16x16 tunnels with Create tracks, and ramps lead down from the surface. It also gives modpack makers a profile autoloader, a custom spawn point and a ghost block cleanup for Lost Cities worlds.</p>
<p><b>Please report bugs with this project to Britakee.</b> Use the Report Bugs button above.</p>

<h3>Gallery</h3>
<div class="spoiler">
<p style="text-align:center" align="center"><img src="https://raw.githubusercontent.com/realBritakee/Create-Lost-Cities-Subways/mc_1211/docs/items/top-view.png" alt="Top view" width="100%"></p>
<p style="text-align:center" align="center"><img src="https://raw.githubusercontent.com/realBritakee/Create-Lost-Cities-Subways/mc_1211/docs/items/underground-subway.png" alt="Underground subway" width="100%"></p>
</div>

<h3>Features</h3>
<ul>
<li><b>Create subway tunnels:</b> 16x16 tunnels with walls, floor, roof, lights and <code>create:track</code> rails replace the vanilla railways.</li>
<li><b>Ramps:</b> two ramp parts (6 and 12 blocks deep) connect the surface with the tunnels, also when Lost Cities mirrors them. Create trains cannot ride the ramps yet; they are walkable. Train-ready ramps are planned.</li>
<li><b>Profile autoloader:</b> new worlds load a chosen Lost Cities profile by themselves, so players do not pick it in the world creation menu.</li>
<li><b>Custom spawn:</b> set the dimension, coordinates and facing direction where players spawn in a new world.</li>
<li><b>Ghost block cleanup:</b> removes ghost block entities left by Lost Cities carving, which reduces log spam and lag.</li>
<li><b>Lost Cities Modern Tweaks:</b> a built-in compatibility pack is used when that mod is installed.</li>
<li><b>Settings:</b> switch the autoloader and the custom spawn on or off and change their values. With Dungeon Config or Almanac they show in the Dungeon Configs menu; otherwise edit <code>config/create_cities_subways-common.toml</code>.</li>
</ul>

<h3>Supported versions</h3>
<table>
<tr><th>Minecraft</th><th>Loader</th><th>Needs</th></tr>
<tr><td>26.3</td><td>NeoForge</td><td>Create: Adapted, The Lost Cities</td></tr>
<tr><td>26.2</td><td>NeoForge</td><td>Create: Adapted, The Lost Cities</td></tr>
<tr><td>26.1.2</td><td>NeoForge</td><td>Create: Adapted, The Lost Cities</td></tr>
<tr><td>26.3</td><td>Fabric</td><td>Create Fly, The Lost Cities (unofficial Fabric port), Forge Config API Port</td></tr>
<tr><td>26.2</td><td>Fabric</td><td>Create Fly, The Lost Cities (unofficial Fabric port), Forge Config API Port</td></tr>
<tr><td>1.21.11</td><td>Fabric</td><td>Create Fly, The Lost Cities (unofficial Fabric port)</td></tr>
<tr><td>1.21.10</td><td>Fabric</td><td>Create Fly, The Lost Cities (unofficial Fabric port)</td></tr>
<tr><td>1.21.8</td><td>Fabric</td><td>Create Fly, The Lost Cities (unofficial Fabric port)</td></tr>
<tr><td>1.21.1</td><td>NeoForge</td><td>Create, The Lost Cities</td></tr>
<tr><td>1.20.1</td><td>Forge</td><td>Create, The Lost Cities</td></tr>
<tr><td>1.20.1</td><td>Fabric</td><td>Create (Fabric), The Lost Cities (unofficial Fabric port)</td></tr>
<tr><td>1.19.2</td><td>Forge</td><td>Create, The Lost Cities</td></tr>
<tr><td>1.18.2</td><td>Forge</td><td>Create, The Lost Cities</td></tr>
</table>

<h3>Where to get the required mods</h3>
<p>Not every Create or Lost Cities build for these versions is on both sites.</p>
<ul>
<li><b>Create</b> (Forge 1.18.2, 1.19.2, 1.20.1, NeoForge 1.21.1, Fabric 1.20.1): the official <a href="https://www.curseforge.com/minecraft/mc-mods/create">Create</a>. Take the file for your Minecraft version and loader.</li>
<li><b>Create Fly</b> (Fabric 1.21.8 and newer): the Fabric port of Create for newer versions, <a href="https://www.curseforge.com/minecraft/mc-mods/create-fly">Create Fly</a>. Use it instead of Create.</li>
<li><b>Create: Adapted</b> (NeoForge 26.1.2, 26.2, 26.3): download it here on CurseForge: <a href="https://www.curseforge.com/minecraft/mc-mods/create-adapted">Create: Adapted</a>. It does not run alone: download the Create 1.21.1 jar (6.0.10) from the official Create page and put it into <code>config/create-adapted/external-assets</code>, <b>not</b> into <code>mods</code>, as the Create: Adapted page describes.</li>
<li><b>The Lost Cities</b> (Forge, NeoForge): <a href="https://www.curseforge.com/minecraft/mc-mods/the-lost-cities">The Lost Cities</a>. The 26.x NeoForge builds are in its Files tab.</li>
<li><b>The Lost Cities for Fabric</b> (unofficial port, not by McJty): <a href="https://www.curseforge.com/minecraft/mc-mods/lostcities-fabric">Lost Cities (Fabric)</a>. For 26.2 and 26.3 take the file from its Files tab. It needs Fabric API and <a href="https://www.curseforge.com/minecraft/mc-mods/forge-config-api-port">Forge Config API Port</a>.</li>
</ul>

<h3>Optional compatibility</h3>
<p>Neither mod is required. <a href="https://www.curseforge.com/minecraft/mc-mods/dungeonconfig">Dungeon Config</a> or <a href="https://www.curseforge.com/minecraft/mc-mods/almanac-lib">Almanac</a> adds a settings menu for Create: Lost Cities Subways (Dungeon Configs, under "Create: Lost Cities Subways"). Without them, edit <code>config/create_cities_subways-common.toml</code>.</p>

<h3>License</h3>
<p>All rights reserved. You may use the mod for free, for personal use and in modpacks, and no credit is needed. Ask Britakee Studios for written permission before you modify it or publish it on its own as a new project.</p>
