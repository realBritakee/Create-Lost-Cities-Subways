# CreateCities

**Minecraft 1.20.1 · NeoForge / Forge**

CreateCities is a datapack + resource pack that overhauls Lost Cities world generation with hand-crafted city districts, custom buildings, a subway and highway rail system, and deep integration with the modpack ecosystem it was built for.

---

## What's Included

- **Custom city districts** — each biome group spawns a distinct city style:
  - 🏡 Suburb Residential (forests, birch, taiga, meadow)
  - 🏢 Highrise Office (plains, savanna, grasslands)
  - 🏨 Highrise Hotel (mountains, snowy peaks, frozen biomes)
  - 🏘️ Highrise Residential (jungle, swamp, cherry grove, lush caves)
  - 🛍️ Retail District (Mediterranean, scrubland, volcanic)
  - 🏚️ Wasteland (desert, badlands, scorched earth)
- **Subway system** — underground rail tunnels with stations across all city types
- **Highway system** — elevated road bridges with crash debris and signage
- **30+ custom buildings** — apartments, offices, hotels, police stations, hospitals, casinos, clubs, and more
- **Multi-block structures** — large landmark buildings spanning multiple city blocks
- **Custom scattered structures** — cabins, food trucks, hideouts, treehouses
- **Loot table integration** — loot adapted for mods in the ecosystem
- **Recipe tweaks** — adjusted crafting for Create, Big Cannons, and other mods
- **Language support** — en_us, cs_cz, es_es, ko_kr, ms_my, pt_br, ru_ru, tr_tu, ua_uk, zh_cn

---

## Required Mods

These mods **must** be installed. The datapack will not function correctly without them.

| Mod | Minimum Version | Purpose |
|-----|----------------|---------|
| [Lost Cities](https://www.curseforge.com/minecraft/mc-mods/the-lost-cities) | 1.20-7.4.11 | City world generation engine |
| [KubeJS](https://www.curseforge.com/minecraft/mc-mods/kubejs) | 2001.x | Data pack scripting and resource loading |
| [Apocalypse Now](https://www.curseforge.com/minecraft/mc-mods/apocalypse-now) | 3.0.1+ | Zombie waves, horde buildings, boss mobs |
| [Zombie Extreme](https://www.curseforge.com/minecraft/mc-mods/zombie-extreme) | 0.2.6+ | Advanced zombie variants and AI |
| [Biomes O' Plenty](https://www.curseforge.com/minecraft/mc-mods/biomes-o-plenty) | 19.0.0.96+ | Biome tags for district assignment |
| [Create: Steam 'n' Rails](https://www.curseforge.com/minecraft/mc-mods/create-steam-n-rails) | latest | Train tracks for the railway system |
| [Create Big Cannons](https://www.curseforge.com/minecraft/mc-mods/create-big-cannons) | 5.9.1+ | Cannon structures, loot, and recipes |
| [Legendary Survival Overhaul](https://www.curseforge.com/minecraft/mc-mods/legendary-survival-overhaul) | 1.20.1-2.3.23.1+ | Survival mechanics (temperature, limb damage, healing) |
| [Nameless Trinkets](https://www.curseforge.com/minecraft/mc-mods/nameless-trinkets) | 1.20.1-1.8.5+ | Trinket items used in loot tables |
| [Diet](https://www.curseforge.com/minecraft/mc-mods/diet) | 2.1.1+1.20.1+ | Food diet system integration |
| [Bakery](https://www.curseforge.com/minecraft/mc-mods/bakery) | 1.1.15+ | Food items in loot tables and recipes |
| [Horror Element](https://www.curseforge.com/minecraft/mc-mods/horror-element) | 1.6.2+ | Horror mob types and structures |
| [Spore](https://www.curseforge.com/minecraft/mc-mods/spore) | 2.1.5+ | Fungal biome content integration |
| [FTB Quests](https://www.curseforge.com/minecraft/mc-mods/ftb-quests-forge) | 2001.4.16+ | Quest system for the guidebook and progression |

---

## Optional Mods

These mods are supported but not required. Content will be added or enhanced when they are present.

| Mod | Purpose |
|-----|---------|
| [Parcool](https://www.curseforge.com/minecraft/mc-mods/parcool) | Parkour skills, ziplines, movement across city rooftops |
| [Animal Pen](https://www.curseforge.com/minecraft/mc-mods/animal-pen) | Animal pen structures in suburban areas |
| [Vinery](https://www.curseforge.com/minecraft/mc-mods/vinery) | Winery buildings and wine loot in retail districts |
| [Farmer's Delight](https://www.curseforge.com/minecraft/mc-mods/farmers-delight) | Food items in loot tables and kitchen structures |
| [Immersive Engineering](https://www.curseforge.com/minecraft/mc-mods/immersive-engineering) | Industrial structures and loot |
| [Artifacts](https://www.curseforge.com/minecraft/mc-mods/artifacts) | Rare artifact loot in buildings |
| [Curios API](https://www.curseforge.com/minecraft/mc-mods/curios) | Required by several optional mods |
| [Display Delight](https://www.curseforge.com/minecraft/mc-mods/display-delight) | Display items in shop and restaurant structures |
| [Fancy Trinkets](https://www.curseforge.com/minecraft/mc-mods/fancy-trinkets) | Trinket loot in buildings |
| [Undead Revamp](https://www.curseforge.com/minecraft/mc-mods/undead-revamp) | Additional undead mob variants |
| [Naturalist](https://www.curseforge.com/minecraft/mc-mods/naturalist) | Wildlife in scattered structures |
| [Item Scrapper](https://www.curseforge.com/minecraft/mc-mods/item-scrapper) | Scrapping recipes for salvaged materials |
| [Critters and Companions](https://www.curseforge.com/minecraft/mc-mods/critters-and-companions) | Small animal encounters near structures |
| [Vanilla Music Discs](https://www.curseforge.com/minecraft/mc-mods/vanilla-music-discs) | Music discs in loot tables |
| [Builders Delight](https://www.curseforge.com/minecraft/mc-mods/builders-delight) | Building material variety in structures |

---

## Installation

### As a standalone datapack (singleplayer)

1. Download and unzip the latest release
2. Place the folder inside your world's `datapacks/` directory:
   ```
   .minecraft/saves/<your world>/datapacks/createcities/
   ```
3. In-game, run `/reload` or create a new world

### As part of a modpack (KubeJS)

Place the contents into your instance's `kubejs/data/` folder:
```
<instance>/kubejs/data/createcities/
```

Make sure `kubejs/data/pack.mcmeta` exists. If it doesn't, create it:
```json
{
  "pack": {
    "pack_format": 15,
    "description": "KubeJS Data Pack"
  }
}
```

---

## Lost Cities Configuration

For the custom city generation to work, Lost Cities must be pointed at the `createcities` profile.

**`config/lostcities/common.toml`**
```toml
[profiles]
    dimensionsWithProfiles = ["minecraft:overworld=createcities"]
```

**`defaultconfigs/lostcities-server.toml`**
```toml
[profiles]
    selectedProfile = "createcities"
```

The `createcities` profile and worldstyle are included in this datapack under `data/createcities/lostcities/`.

---

## City Districts

Each district spawns in a different biome group. The district type affects building style, street layout, park design, and loot tables.

| District | Biomes | Buildings |
|----------|--------|-----------|
| Suburb Residential | Forest, birch, taiga, meadow, dark forest | Apartments, houses, shops, gas stations |
| Highrise Office | Plains, savanna, windswept hills | Office towers, police station, bank |
| Highrise Hotel | Mountains, snowy peaks, frozen rivers | Hotels, premium stores, clubs |
| Highrise Residential | Jungle, swamp, cherry grove, lush caves | Residential towers, community center, hospital |
| Retail District | Scrubland, crag, volcanic, Mediterranean | Shops, restaurants, gallery, market |
| Wasteland | Desert, badlands, scorched earth | Damaged buildings, crash sites, ruins |

---

## Version

`5.10.14` — Minecraft 1.20.1 · Forge 47+

---

## License

All Rights Reserved · © TqLxQuanZ
