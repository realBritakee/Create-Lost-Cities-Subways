# Create: Cities - no_kubejs branch

> **Branch: `no_kubejs`** - This branch removes the KubeJS dependency. All 109 KubeJS scripts have been moved to `kubejs/notused/`. The core worldgen, buildings, palettes, loot tables and Lost Cities integration in `src/` work without KubeJS. Remove the `kubejs-forge`, `rhino`, `kubejs-create`, and `entityjs` mods when using this branch. Mods that were only referenced by KubeJS recipes are marked *(KubeJS only)* in the mod lists below.

---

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
| [KubeJS](https://www.curseforge.com/minecraft/mc-mods/kubejs) | 2001.x | Data pack scripting and resource loading *(KubeJS only - not needed on no_kubejs branch)* |
| [Apocalypse Now](https://www.curseforge.com/minecraft/mc-mods/apocalypse-now) | 3.0.1+ | Zombie waves, horde buildings, boss mobs |
| [Zombie Extreme](https://www.curseforge.com/minecraft/mc-mods/zombie-extreme) | 0.2.6+ | Advanced zombie variants and AI |
| [Biomes O' Plenty](https://www.curseforge.com/minecraft/mc-mods/biomes-o-plenty) | 19.0.0.96+ | Biome tags for district assignment |
| [Create Big Cannons](https://www.curseforge.com/minecraft/mc-mods/create-big-cannons) | 5.9.1+ | Cannon structures, loot, and recipes |
| [Ritchie's Projectile Lib](https://www.curseforge.com/minecraft/mc-mods/ritchies-projectile-lib) | 2.1.0+ | Required dependency of Create Big Cannons |
| [Lost Worlds](https://www.curseforge.com/minecraft/mc-mods/lost-worlds) | 1.20-0.0.3+ | Abyss dimension chunk generator (used by the createcities:abyss dimension) |
| [Legendary Survival Overhaul](https://www.curseforge.com/minecraft/mc-mods/legendary-survival-overhaul) | 1.20.1-2.3.23.1+ | Survival mechanics (temperature, limb damage, healing) |
| [Nameless Trinkets](https://www.curseforge.com/minecraft/mc-mods/nameless-trinkets) | 1.20.1-1.8.5+ | Trinket items used in loot tables |
| [Diet](https://www.curseforge.com/minecraft/mc-mods/diet) | 2.1.1+1.20.1+ | Food diet system integration |
| [Bakery](https://www.curseforge.com/minecraft/mc-mods/bakery) | 1.1.15+ | Food items in loot tables and recipes |
| [Horror Element](https://www.curseforge.com/minecraft/mc-mods/horror-element) | 1.6.2+ | Horror mob types and structures |
| [Spore](https://www.curseforge.com/minecraft/mc-mods/spore) | 2.1.5+ | Fungal biome content integration |
| [FTB Quests](https://www.curseforge.com/minecraft/mc-mods/ftb-quests-forge) | 2001.4.16+ | Quest system for the guidebook and progression *(KubeJS only - not needed on no_kubejs branch)* |
| [Custom Portal API](https://www.curseforge.com/minecraft/mc-mods/custom-portal-api) | 0.0.1+ | Required by the Abyss portal KubeJS script (`logics/abyss_portal.js`) *(KubeJS only - not needed on no_kubejs branch)* |
| [DragN Vehicles](https://www.curseforge.com/minecraft/mc-mods/dragn-vehicles) | 1.3.2+ | Required dependency of Refueled *(KubeJS only - not needed on no_kubejs branch)* |
| [Another Furniture](https://www.curseforge.com/minecraft/mc-mods/another-furniture) | 3.0.4+ | Furniture blocks used in building palettes — missing causes chunk gen errors |
| [Craft Furniture Mod (CFM)](https://www.curseforge.com/minecraft/mc-mods/cfm) | 7.0.0-pre36+ | Furniture/hedge/bench blocks used in park and building palettes |
| [Create Deco](https://www.curseforge.com/minecraft/mc-mods/create-deco) | 2.0.3+ | Decorative blocks (lamps, panels) used in city palettes |
| [Embellish Craft](https://www.curseforge.com/minecraft/mc-mods/embellishcraft) | 7.0.0.0+ | Stone/metal/marble blocks and furniture used in building palettes |
| [Redeco](https://www.curseforge.com/minecraft/mc-mods/redeco) | 1.14.1+ | Decorative blocks (gravestones, benches) used in palettes |
| [Refurbished Furniture](https://www.curseforge.com/minecraft/mc-mods/refurbished-furniture) | 1.0.20+ | Sofa, fence, and furniture blocks used in building palettes |
| [Simply Light](https://www.curseforge.com/minecraft/mc-mods/simply-light) | 1.4.6+ | Illuminant light blocks used in building palettes |
| [This Rocks!](https://www.curseforge.com/minecraft/mc-mods/this-rocks) | 1.5.1+ | Decorative rock/stick blocks used in scattered structure palettes |
| [Quark](https://www.curseforge.com/minecraft/mc-mods/quark) | 4.0-462+ | `quark:iron_rod` used in highway bridge palette — missing causes chunk gen errors |
| [Zeta](https://www.curseforge.com/minecraft/mc-mods/zeta) | 1.0-31+ | Required dependency of Quark |
| [Just Outdoor Stuffs](https://www.curseforge.com/minecraft/mc-mods/just-outdoor-stuffs) | 1.0.2+ | Outdoor decoration blocks used in park and garden palettes |
| [Plushie Buddies](https://www.curseforge.com/minecraft/mc-mods/plushie-buddies) | 0.1.6+ | Plushie blocks used in building palettes |
| [Vertical Slab Compat](https://www.curseforge.com/minecraft/mc-mods/vertical-slab-compat) | 2.5+ | Vertical slab variants for EmbellishCraft blocks used in palettes |
| [Engineered Schematics](https://www.curseforge.com/minecraft/mc-mods/engineered-schematics) | 1.2.3+ | Schematic table block used in building palettes |
| [MOA Decor: Art](https://www.curseforge.com/minecraft/mc-mods/moadecor) | 1.20.1+ | Decorative art blocks used in building palettes |
| [MOA Decor: Bath](https://www.curseforge.com/minecraft/mc-mods/moadecor) | 1.20.1+ | Bathroom fixture blocks used in building palettes |
| [MOA Decor: Science](https://www.curseforge.com/minecraft/mc-mods/moadecor) | 1.20.1+ | Science lab blocks used in building palettes |
| [Comforts](https://www.curseforge.com/minecraft/mc-mods/comforts) | 6.4.0+ | Sleeping bag and hammock blocks used in building palettes |
| [Create: Crafts & Additions](https://www.curseforge.com/minecraft/mc-mods/createaddition) | 1.3.2+ | Create addon blocks used in industrial palettes |
| [Fast Paintings](https://www.curseforge.com/minecraft/mc-mods/fast-paintings) | 1.2.7+ | Painting blocks used in interior palettes |
| [Interiors](https://www.curseforge.com/minecraft/mc-mods/interiors) | 0.5.6+ | Interior decoration blocks used in building palettes |
| [Chalk](https://www.curseforge.com/minecraft/mc-mods/chalk) | 1.6.7+ | Chalk marking blocks used in building palettes |
| [Create: Central Kitchen](https://www.curseforge.com/minecraft/mc-mods/create-central-kitchen) | 1.4.3+ | Kitchen appliance blocks used in restaurant palettes |
| [Create: Diesel Generators](https://www.curseforge.com/minecraft/mc-mods/create-diesel-generators) | 1.3.5+ | Generator blocks used in industrial palettes |
| [Exposure](https://www.curseforge.com/minecraft/mc-mods/exposure) | 1.7.16+ | Camera/photo blocks used in building palettes |
| [TACZ (TaCZ)](https://www.curseforge.com/minecraft/mc-mods/timeless-and-classics-zero) | 1.1.6+ | Gun rack and display blocks used in building palettes |
| [Paladin's Furniture Mod](https://www.curseforge.com/minecraft/mc-mods/paladins-furniture) | 1.4.4+ | Sink, toilet, fridge, freezer blocks used in hospital and park palettes |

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
| [Fancy Trinkets](https://www.curseforge.com/minecraft/mc-mods/fancy-trinkets) | Trinket loot in buildings (badges, dog tags, etc.) |
| [Undead Revamp](https://www.curseforge.com/minecraft/mc-mods/undead-revamp) | Additional undead mob variants |
| [Naturalist](https://www.curseforge.com/minecraft/mc-mods/naturalist) | Wildlife in scattered structures |
| [Item Scrapper](https://www.curseforge.com/minecraft/mc-mods/item-scrapper) | Scrapping recipes for salvaged materials — scrappable tags defined in KubeJS *(reduced functionality on no_kubejs branch)* |
| [Critters and Companions](https://www.curseforge.com/minecraft/mc-mods/critters-and-companions) | Small animal encounters near structures |
| [Vanilla Music Discs](https://www.curseforge.com/minecraft/mc-mods/vanilla-music-discs) | Music discs in loot tables |
| [Builders Delight](https://www.curseforge.com/minecraft/mc-mods/builders-delight) | Building material variety in structures |
| [Enhanced AI](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai) | AI entity type tags used for mob behaviour overrides |
| [Lost Radar](https://www.curseforge.com/minecraft/mc-mods/lost-radar) | Radar item loot and GUI texture overrides |
| [Create: Radar](https://www.curseforge.com/minecraft/mc-mods/create-radar) | Loot tables for radar block drops |
| [Zombie Awareness](https://www.curseforge.com/minecraft/mc-mods/zombie-awareness) | Custom sound overrides for zombie awareness behaviour |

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

## KubeJS Scripts

The `kubejs/` folder contains startup, server, and client scripts that power CreateCities gameplay systems. These scripts register custom items, rebalance armor/weapons, add crafting recipes, define loot tags, and manage worldgen. Below is a breakdown of every script and which mods it depends on.

### Startup Scripts (item registration & modification)

| Script | What it does | Mod required |
|--------|-------------|---------------|
| `startup_scripts/items/badges.js` | Registers all badge items (`createcities:*_badge`) | — |
| `startup_scripts/items/materials.js` | Registers crafting materials (rubber, fiber, steel alloy, gun parts, etc.) | — |
| `startup_scripts/items/bullet_casings.js` | Registers bullet casing items | — |
| `startup_scripts/items/molds.js` | Registers ammo mold items | — |
| `startup_scripts/items/skill_books.js` | Registers skill book items | — |
| `startup_scripts/items/flyer.js` | Registers flyer/leaflet item | — |
| `startup_scripts/items/incomplete.js` | Registers incomplete crafting component items | — |
| `startup_scripts/items/misc.js` | Registers advancement display items, horde calendar, survivor radar; rebalances IE glider durability | [Immersive Engineering](https://www.curseforge.com/minecraft/mc-mods/immersive-engineering) *(optional — skipped if absent)* |
| `startup_scripts/weapons/*.js` | Rebalances damage/durability for all melee weapons (axes, bats, fists, hammers, hoes, knives, maces, machetes, shovels, swords, misc) | [Apocalypse Now](https://www.curseforge.com/minecraft/mc-mods/apocalypse-now) *(optional — skipped if absent)* |
| `startup_scripts/armors/tier_1.js` | Rebalances leather + Apocalypse Now tier 1 armors + Create: SA copper/zinc | [Apocalypse Now](https://www.curseforge.com/minecraft/mc-mods/apocalypse-now), [Create: Steam 'n' Rails](https://www.curseforge.com/minecraft/mc-mods/create-steam-n-rails) *(both optional)* |
| `startup_scripts/armors/tier_2.js` | Rebalances chainmail + Apocalypse Now tier 2 armors + Create: SA jetpacks | [Apocalypse Now](https://www.curseforge.com/minecraft/mc-mods/apocalypse-now), [Create: Steam 'n' Rails](https://www.curseforge.com/minecraft/mc-mods/create-steam-n-rails) *(both optional)* |
| `startup_scripts/armors/tier_3.js` | Rebalances IE steel + Apocalypse Now tier 3 armors | [Apocalypse Now](https://www.curseforge.com/minecraft/mc-mods/apocalypse-now), [Immersive Engineering](https://www.curseforge.com/minecraft/mc-mods/immersive-engineering) *(both optional)* |
| `startup_scripts/armors/tier_4.js` | Rebalances netherite + Apocalypse Now SWAT/Juggernaut armors | [Apocalypse Now](https://www.curseforge.com/minecraft/mc-mods/apocalypse-now) *(optional)* |
| `startup_scripts/entity/attribute.js` | Adjusts entity attributes (health, speed, damage) | [Legendary Survival Overhaul](https://www.curseforge.com/minecraft/mc-mods/legendary-survival-overhaul) *(optional)* |
| `startup_scripts/food/food_value.js` | Rebalances food hunger/saturation values | [Apocalypse Now](https://www.curseforge.com/minecraft/mc-mods/apocalypse-now), [Farmer's Delight](https://www.curseforge.com/minecraft/mc-mods/farmers-delight) *(both optional)* |
| `startup_scripts/logics/abyss_portal.js` | Registers the Abyss dimension portal activation logic | [Create](https://www.curseforge.com/minecraft/mc-mods/create), [Lost Cities](https://www.curseforge.com/minecraft/mc-mods/lostcities), [Lost Worlds](https://www.curseforge.com/minecraft/mc-mods/lostworlds) |
| `startup_scripts/logics/ore_removal.js` | Removes conflicting ores from worldgen | [Zombie Extreme](https://www.curseforge.com/minecraft/mc-mods/zombie-extreme), [Undead Revamp](https://www.curseforge.com/minecraft/mc-mods/undead-revamp) *(optional — skipped if absent)* |
| `startup_scripts/removals.js` | Removes vanilla items (enchanting table, diamond/gold armor, ender eye) and optional mod items (CGM guns, bigreactors, securitycraft, quark, nameless trinkets, apocalypsenow originals, etc.) | Vanilla only required; all mod removals are silently skipped if mod is absent |

### Server Scripts (recipes, tags, functions)

| Script group | What it does | Mods required |
|-------------|-------------|----------------|
| `recipes/createcities/*.js` | All custom crafting recipes (armor, weapons, materials, ammo, gun parts, ore processing, arc furnace, cures, repairs) | [Immersive Engineering](https://www.curseforge.com/minecraft/mc-mods/immersive-engineering) *(arc furnace)*, [Apocalypse Now](https://www.curseforge.com/minecraft/mc-mods/apocalypse-now) |
| `recipes/apocalypsenow/*.js` | Replaces vanilla food + item recipes from Apocalypse Now | [Apocalypse Now](https://www.curseforge.com/minecraft/mc-mods/apocalypse-now) |
| `recipes/legendarysurvivaloverhaul/medical.js` | Rebalances LSO medical item recipes | [Legendary Survival Overhaul](https://www.curseforge.com/minecraft/mc-mods/legendary-survival-overhaul) |
| `recipes/immersive_aircraft/items.js` | Custom recipes for IA items *(skipped if mod absent)* | [Immersive Aircraft](https://www.curseforge.com/minecraft/mc-mods/immersive-aircraft) *(optional)* |
| `recipes/refinedstorage/items.js` | Custom RS recipes *(skipped if mod absent)* | [Refined Storage](https://www.curseforge.com/minecraft/mc-mods/refined-storage) *(optional)* |
| `recipes/securitycraft/items.js` | Custom SecurityCraft recipes *(skipped if mod absent)* | [SecurityCraft](https://www.curseforge.com/minecraft/mc-mods/security-craft) *(optional)* |
| `recipes/simpleplanes/items.js` | SimplePlanes recipes *(skipped if mod absent)* | [SimplePlanes](https://www.curseforge.com/minecraft/mc-mods/simple-planes) *(optional)* |
| `recipes/pipez/items.js` | Pipez recipes *(skipped if mod absent)* | [Pipez](https://www.curseforge.com/minecraft/mc-mods/pipez) *(optional)* |
| `recipes/wormhole/items.js` | Wormhole mod recipes *(skipped if mod absent)* | [Wormhole](https://www.curseforge.com/minecraft/mc-mods/wormhole) *(optional)* |
| `recipes/refueled/*.js` | Refueled vehicle/body recipes *(skipped if mod absent)* | [Refueled](https://modrinth.com/mod/refueled) *(optional)* |
| `recipes/sophisticated_backpack/items.js` | Backpack recipes *(skipped if mod absent)* | [Sophisticated Backpacks](https://www.curseforge.com/minecraft/mc-mods/sophisticated-backpacks) *(optional)* |
| `tags/*.js` | Item/block tags for diet, loot, melee, armor, bullets, lostcities biomes, etc. | [Diet](https://www.curseforge.com/minecraft/mc-mods/diet), [Lost Cities](https://www.curseforge.com/minecraft/mc-mods/lostcities), [Apocalypse Now](https://www.curseforge.com/minecraft/mc-mods/apocalypse-now) |
| `removal/items.js` / `removal/mods.js` | Removes items and full mod registries at server load | [Zombie Extreme](https://www.curseforge.com/minecraft/mc-mods/zombie-extreme), [Undead Revamp](https://www.curseforge.com/minecraft/mc-mods/undead-revamp) *(all removals silently skipped if mod absent)* |
| `functions/*.js` | Game logic: horde calendar, survivor radar, gas mask, flyer usage, mining mobs, spawn commands, skill books | [Apocalypse Now](https://www.curseforge.com/minecraft/mc-mods/apocalypse-now), [The Hordes](https://www.curseforge.com/minecraft/mc-mods/the-hordes) |

### Client Scripts

| Script | What it does | Mods required |
|--------|-------------|----------------|
| `client_scripts/jei.js` | Hides removed/unused items from JEI | [JEI](https://www.curseforge.com/minecraft/mc-mods/jei) / [REI](https://www.curseforge.com/minecraft/mc-mods/roughly-enough-items) *(optional)* |

### Summary: Mods that MUST be installed for KubeJS scripts to work correctly

| Mod | Why |
|-----|-----|
| [KubeJS](https://www.curseforge.com/minecraft/mc-mods/kubejs) + [Rhino](https://www.curseforge.com/minecraft/mc-mods/rhino) | Script engine — mandatory |
| [Apocalypse Now](https://www.curseforge.com/minecraft/mc-mods/apocalypse-now) | Armor/weapon rebalancing, item removals, food recipes, spawn logic |
| [Lost Cities](https://www.curseforge.com/minecraft/mc-mods/lostcities) | City biome tags, abyss portal |
| [Create](https://www.curseforge.com/minecraft/mc-mods/create) | Abyss portal activation |
| [Lost Worlds](https://www.curseforge.com/minecraft/mc-mods/lostworlds) | Abyss dimension (required by abyss portal script) |
| [Custom Portal API](https://www.curseforge.com/minecraft/mc-mods/custom-portal-api) | Abyss portal script uses `CustomPortalBuilder` directly — hard crash if missing |
| [Diet](https://www.curseforge.com/minecraft/mc-mods/diet) | Diet category tags |

### Summary: Mods that are optional but have dedicated script support

| Mod | Scripts that support it |
|-----|-------------------------|
| [Immersive Engineering](https://www.curseforge.com/minecraft/mc-mods/immersive-engineering) | Tier 3 armor rebalancing, arc furnace recipes, glider durability |
| [Create: Steam 'n' Rails](https://www.curseforge.com/minecraft/mc-mods/create-steam-n-rails) | Tier 2/3 armor rebalancing, item removals *(optional, skipped if absent)* |
| [Legendary Survival Overhaul](https://www.curseforge.com/minecraft/mc-mods/legendary-survival-overhaul) | Medical recipes, entity attributes |
| [Farmer's Delight](https://www.curseforge.com/minecraft/mc-mods/farmers-delight) | Food value rebalancing |
| [Zombie Extreme](https://www.curseforge.com/minecraft/mc-mods/zombie-extreme) | Ore removal, mod item purge |
| [Undead Revamp](https://www.curseforge.com/minecraft/mc-mods/undead-revamp) | Ore removal, mod item purge |
| [Nameless Trinkets](https://www.curseforge.com/minecraft/mc-mods/nameless-trinkets) | Trinket item removals |
| [Artifacts](https://www.curseforge.com/minecraft/mc-mods/artifacts) | Artifact item removals |
| [FancyTrinkets](https://www.curseforge.com/minecraft/mc-mods/fancy-trinkets) | Badge trinket registration via `defaultconfigs/fancytrinkets-server.toml` |
| [The Hordes](https://www.curseforge.com/minecraft/mc-mods/the-hordes) | Horde calendar and beacon logic |
| [Immersive Aircraft](https://www.curseforge.com/minecraft/mc-mods/immersive-aircraft) | IA item recipes |
| [Refined Storage](https://www.curseforge.com/minecraft/mc-mods/refined-storage) | RS item recipes |
| [SecurityCraft](https://www.curseforge.com/minecraft/mc-mods/security-craft) | SC item recipes + removals |
| [Sophisticated Backpacks](https://www.curseforge.com/minecraft/mc-mods/sophisticated-backpacks) | Backpack recipes + removals |

> **Note:** All `ItemEvents.modification`, `removal`, and recipe scripts for optional mods are silently skipped by KubeJS if the mod is not installed — they will not crash the game.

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
