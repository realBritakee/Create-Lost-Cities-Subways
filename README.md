# Create: Cities - no_kubejs branch

> **Branch: `no_kubejs`** — This branch removes the KubeJS dependency entirely. All 109 KubeJS scripts are archived in `kubejs/notused/`. The Lost Cities world generation, city buildings, palettes, loot tables, and structure data in `src/` all work without KubeJS installed. Custom items, weapon/armor rebalancing, crafting recipes, game logic scripts, and the quest system are not available on this branch.

---

**Minecraft 1.20.1 · Forge 47+**

Create: Cities is a datapack + resource pack that overhauls Lost Cities world generation with hand-crafted city districts, custom buildings, a subway and highway rail system, and loot table integration across 40+ mods.

---

## What Works Without KubeJS

- All city district generation (suburb, highrise, retail, wasteland)
- All 30+ custom buildings with full block palettes
- Subway and highway infrastructure
- Loot tables in all buildings and structures
- Scattered structures (hideouts, food trucks, cabins)
- Multi-block landmark buildings
- Mod block integration in palettes (furniture, weapons displays, vehicles, etc.)
- Language support (en_us, cs_cz, es_es, ko_kr, ms_my, pt_br, ru_ru, tr_tu, ua_uk, zh_cn)

## What Is Not Available Without KubeJS

- Custom items (weapons, armor tiers, bullets, badges, skill books, gas mask, radar)
- Crafting recipes for custom items
- Horde calendar and horde beacon logic
- Gas mask system
- Survivor radar
- Abyss dimension portal activation
- Ore removal from worldgen
- FTB Quests progression system
- Item Scrapper tag integration (scrapping recipes still work via datapack)

---

## Required Mods

These mods must be installed. Missing any will cause chunk generation errors or a crash at startup.

| Mod | Minimum Version | Purpose |
|-----|----------------|---------|
| [Lost Cities](https://www.curseforge.com/minecraft/mc-mods/the-lost-cities) | 1.20-7.4.11 | City world generation engine |
| [Apocalypse Now](https://www.curseforge.com/minecraft/mc-mods/apocalypse-now) | 3.0.1+ | Zombie waves, horde buildings, boss mobs, palette blocks |
| [Zombie Extreme](https://www.curseforge.com/minecraft/mc-mods/zombie-extreme) | 0.2.6+ | Advanced zombie variants and palette blocks |
| [Biomes O' Plenty](https://www.curseforge.com/minecraft/mc-mods/biomes-o-plenty) | 19.0.0.96+ | Biome tags for district assignment |
| [Create](https://www.curseforge.com/minecraft/mc-mods/create) | 6.0.6+ | Core Create blocks used in industrial palettes |
| [Create Big Cannons](https://www.curseforge.com/minecraft/mc-mods/create-big-cannons) | 5.9.1+ | Cannon structures and palette blocks |
| [Ritchie's Projectile Lib](https://www.curseforge.com/minecraft/mc-mods/ritchies-projectile-lib) | 2.1.0+ | Required dependency of Create Big Cannons |
| [Refueled](https://modrinth.com/mod/refueled) | 2.4.2 | Vehicle blocks used in 310+ palette files — missing causes chunk gen errors. **Use exactly 2.4.2** — newer versions may break. |
| [DragN Vehicles](https://www.curseforge.com/minecraft/mc-mods/dragn-vehicles) | 1.3.2 | Required dependency of Refueled. **Use exactly 1.3.2** — version 1.4 moves the `Motorcycle` class and breaks Refueled's mixin, causing a crash at startup. |
| [Nameless Trinkets](https://www.curseforge.com/minecraft/mc-mods/nameless-trinkets) | 1.20.1-1.8.5+ | Trinket items used in loot tables |
| [Bakery](https://www.curseforge.com/minecraft/mc-mods/bakery) | 1.1.15+ | Food blocks and items in palettes and loot tables |
| [Let's Do API](https://www.curseforge.com/minecraft/mc-mods/lets-do-api) | 1.2.15+ | Required dependency of Bakery and Vinery |
| [Horror Element](https://www.curseforge.com/minecraft/mc-mods/horror-element) | 1.6.2+ | Horror mob structures |
| [Another Furniture](https://www.curseforge.com/minecraft/mc-mods/another-furniture) | 3.0.4+ | Furniture blocks in building palettes — missing causes chunk gen errors |
| [Craft Furniture Mod (CFM)](https://www.curseforge.com/minecraft/mc-mods/cfm) | 7.0.0-pre36+ | Furniture and hedge blocks in park and building palettes |
| [Create Deco](https://www.curseforge.com/minecraft/mc-mods/create-deco) | 2.0.3+ | Decorative blocks in city palettes |
| [Embellish Craft](https://www.curseforge.com/minecraft/mc-mods/embellishcraft) | 7.0.0.0+ | Stone, metal, and marble blocks in building palettes |
| [Redeco](https://www.curseforge.com/minecraft/mc-mods/redeco) | 1.14.1+ | Gravestones and bench blocks in palettes |
| [Refurbished Furniture](https://www.curseforge.com/minecraft/mc-mods/refurbished-furniture) | 1.0.20+ | Sofa and furniture blocks in building palettes |
| [Simply Light](https://www.curseforge.com/minecraft/mc-mods/simply-light) | 1.4.6+ | Light fixture blocks — used in 3000+ palette entries |
| [Quark](https://www.curseforge.com/minecraft/mc-mods/quark) | 4.0-462+ | `quark:iron_rod` in highway bridge palette — missing causes chunk gen errors |
| [Zeta](https://www.curseforge.com/minecraft/mc-mods/zeta) | 1.0-31+ | Required dependency of Quark |
| [Just Outdoor Stuffs](https://www.curseforge.com/minecraft/mc-mods/just-outdoor-stuffs) | 1.0.2+ | Outdoor decoration blocks in park and garden palettes |
| [Plushie Buddies](https://www.curseforge.com/minecraft/mc-mods/plushie-buddies) | 0.1.6+ | Plushie blocks in building palettes |
| [Vertical Slab Compat](https://www.curseforge.com/minecraft/mc-mods/vertical-slab-compat) | 2.5+ | Vertical slab variants for EmbellishCraft blocks |
| [Engineered Schematics](https://www.curseforge.com/minecraft/mc-mods/engineered-schematics) | 1.2.3+ | Schematic table blocks in building palettes |
| [Comforts](https://www.curseforge.com/minecraft/mc-mods/comforts) | 6.4.0+ | Sleeping bag and hammock blocks in palettes |
| [Create: Crafts & Additions](https://www.curseforge.com/minecraft/mc-mods/createaddition) | 1.3.2+ | Create addon blocks in industrial palettes |
| [Fast Paintings](https://www.curseforge.com/minecraft/mc-mods/fast-paintings) | 1.2.7+ | Painting blocks in interior palettes |
| [Dark Paintings](https://www.curseforge.com/minecraft/mc-mods/dark-paintings) | 17.0.4+ | Painting variants used in building palettes |
| [Texels Paintings](https://www.curseforge.com/minecraft/mc-mods/texels-paintings) | 10.3.1+ | Painting variants used in building palettes |
| [Interiors](https://www.curseforge.com/minecraft/mc-mods/interiors) | 0.5.6+ | Interior decoration blocks in palettes |
| [Create: Central Kitchen](https://www.curseforge.com/minecraft/mc-mods/create-central-kitchen) | 1.4.3b | Kitchen appliance blocks in restaurant palettes. **Requires Farmer's Delight 1.2.9** — FD 1.3.0 removed the `BASKET` field Central Kitchen depends on, causing a crash during modload. |
| [MOAdecor ART](https://www.curseforge.com/minecraft/mc-mods/moadecor-art) | 1.20.1 | Art and music prop blocks (paintings, instruments, sculptures) used in building palettes — missing causes chunk gen errors |
| [MOAdecor BATH](https://www.curseforge.com/minecraft/mc-mods/moadecor-bath) | 1.20.1 | Bathroom fixture blocks used in building palettes — missing causes chunk gen errors |
| [MOAdecor SCIENCE](https://www.curseforge.com/minecraft/mc-mods/moadecor-science) | 1.20.1 | Lab and science prop blocks used in building palettes — missing causes chunk gen errors |
| [Night Config Fixes](https://modrinth.com/mod/nightconfig-fixes) | 8.0.0+ | Fixes a Forge 1.20.1 bug where creating a second world in the same session causes a crash. Required on all Windows machines. |
| [Create: Diesel Generators](https://www.curseforge.com/minecraft/mc-mods/create-diesel-generators) | 1.3.5+ | Generator blocks in industrial palettes |
| [TACZ](https://www.curseforge.com/minecraft/mc-mods/timeless-and-classics-zero) | 1.1.6+ | Gun rack and display blocks in building palettes |
| [Paladin's Furniture Mod](https://www.curseforge.com/minecraft/mc-mods/paladins-furniture) | 1.4.4+ | Sink, toilet, fridge, and freezer blocks in hospital and park palettes |
| [SecurityCraft](https://www.curseforge.com/minecraft/mc-mods/security-craft) | 1.9.12+ | Security blocks used in building palettes |
| [Refined Storage](https://www.curseforge.com/minecraft/mc-mods/refined-storage) | 1.12.4+ | Storage blocks used in building palettes |
| [Immersive Engineering](https://www.curseforge.com/minecraft/mc-mods/immersive-engineering) | 10.2.0+ | Industrial blocks and structures in palettes |

---

## Optional Mods

These mods are supported via loot tables, loot modifiers, or structure data. Content is added when they are present, skipped silently when absent.

| Mod | Purpose |
|-----|---------|
| [Animal Pen](https://www.curseforge.com/minecraft/mc-mods/animal-pen) | Animal pen structures in suburban areas |
| [Vinery](https://www.curseforge.com/minecraft/mc-mods/vinery) | Winery buildings and wine loot in retail districts |
| [Farmer's Delight](https://www.curseforge.com/minecraft/mc-mods/farmers-delight) | Food items in loot tables and kitchen palette blocks. **Use version 1.2.9** — version 1.3.0 breaks Create: Central Kitchen. |
| [Builders Delight](https://www.curseforge.com/minecraft/mc-mods/builders-delight) | Building material variety in structures |
| [Naturalist](https://www.curseforge.com/minecraft/mc-mods/naturalist) | Wildlife loot in scattered structures |
| [Critters and Companions](https://www.curseforge.com/minecraft/mc-mods/critters-and-companions) | Small animal encounter loot near structures |
| [Undead Revamp](https://www.curseforge.com/minecraft/mc-mods/undead-revamp) | Additional undead mob loot tables and structures |
| [Display Delight](https://www.curseforge.com/minecraft/mc-mods/display-delight) | Display items in shop and restaurant loot |
| [Fancy Trinkets](https://www.curseforge.com/minecraft/mc-mods/fancy-trinkets) | Trinket loot modifiers for buildings |
| [Nameless Trinkets](https://www.curseforge.com/minecraft/mc-mods/nameless-trinkets) | Trinket loot modifiers for buildings |
| [Item Scrapper](https://www.curseforge.com/minecraft/mc-mods/item-scrapper) | Scrapping recipes for salvaged city materials |
| [Vanilla Music Discs](https://www.curseforge.com/minecraft/mc-mods/vanilla-music-discs) | Music disc structures and loot |
| [The Hordes](https://www.curseforge.com/minecraft/mc-mods/the-hordes) | Horde mob data and sound assets |
| [Zombie Awareness](https://www.curseforge.com/minecraft/mc-mods/zombie-awareness) | Zombie awareness sound overrides |
| [Lost Worlds](https://www.curseforge.com/minecraft/mc-mods/lost-worlds) | Abyss dimension chunk generator (dimension exists but portal is inactive without KubeJS) |
| [Enhanced AI](https://www.curseforge.com/minecraft/mc-mods/enhanced-ai) | Advanced mob AI (no CC data on this branch) |
| [Zombie Awareness](https://www.curseforge.com/minecraft/mc-mods/zombie-awareness) | Custom sound overrides |

---

## Installation

1. Download and install all required mods listed above
2. Add the `Create-Cities-1.0.jar` to your instance `mods/` folder
3. Configure Lost Cities to use the `createcities` profile:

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

4. Create a new world — Lost Cities will generate the city automatically

---

## Lost Cities Profile

The `createcities` profile and world style are included in the JAR under `data/createcities/lostcities/`. Six city districts spawn based on biome group:

| District | Biomes |
|----------|--------|
| Suburb Residential | Forest, birch, taiga, meadow, dark forest |
| Highrise Office | Plains, savanna, windswept hills |
| Highrise Hotel | Mountains, snowy peaks, frozen biomes |
| Highrise Residential | Jungle, swamp, cherry grove, lush caves |
| Retail District | Scrubland, volcanic, Mediterranean |
| Wasteland | Desert, badlands, scorched earth |

---

## Branches

| Branch | Description |
|--------|-------------|
| `mc_1201` | Full version with KubeJS — custom items, recipes, game logic, quests |
| `no_kubejs` | This branch — pure datapack, no KubeJS required |

---

## Version

`5.10.14` — Minecraft 1.20.1 · Forge 47+

---

## License

All Rights Reserved · © TqLxQuanZ
