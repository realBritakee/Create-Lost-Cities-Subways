// priority: 0
console.info('Loaded skill_guide_book.js')

let bookXPs = {
    'createcities:basic_combat_guide': 25,
    'createcities:intermediate_combat_guide': 100,
    'createcities:advanced_combat_guide': 200,
    'createcities:basic_precision_guide': 25,
    'createcities:intermediate_precision_guide': 100,
    'createcities:advanced_precision_guide': 200,
    'createcities:basic_defense_guide': 5,
    'createcities:intermediate_defense_guide': 10,
    'createcities:advanced_defense_guide': 25,
    'createcities:basic_vitality_guide': 5,
    'createcities:intermediate_vitality_guide': 10,
    'createcities:advanced_vitality_guide': 25,
    'createcities:basic_athlete_guide': 500,
    'createcities:intermediate_athlete_guide': 1500,
    'createcities:advanced_athlete_guide': 3000,
    'createcities:basic_endurance_guide': 1000,
    'createcities:intermediate_endurance_guide': 2000,
    'createcities:advanced_endurance_guide': 4000,
    'createcities:basic_spelunker_guide': 15,
    'createcities:intermediate_spelunker_guide': 50,
    'createcities:advanced_spelunker_guide': 100,
}

let bookCategory = {
    'createcities:basic_combat_guide': "combat",
    'createcities:intermediate_combat_guide': "combat",
    'createcities:advanced_combat_guide': "combat",
    'createcities:basic_precision_guide': "precision",
    'createcities:intermediate_precision_guide': "precision",
    'createcities:advanced_precision_guide': "precision",
    'createcities:basic_defense_guide': "defense",
    'createcities:intermediate_defense_guide': "defense",
    'createcities:advanced_defense_guide': "defense",
    'createcities:basic_vitality_guide': "vitality",
    'createcities:intermediate_vitality_guide': "vitality",
    'createcities:advanced_vitality_guide': "vitality",
    'createcities:basic_athlete_guide': "athlete",
    'createcities:intermediate_athlete_guide': "athlete",
    'createcities:advanced_athlete_guide': "athlete",
    'createcities:basic_endurance_guide': "endurance",
    'createcities:intermediate_endurance_guide': "endurance",
    'createcities:advanced_endurance_guide': "endurance",
    'createcities:basic_spelunker_guide': "spelunker",
    'createcities:intermediate_spelunker_guide': "spelunker",
    'createcities:advanced_spelunker_guide': "spelunker"
}

ItemEvents.rightClicked(event => {
	let player = event.player
    let item = player.mainHandItem

    if (item.id in bookXPs)
    {
        let command = `puffish_skills experience add ${player.username} puffish_skills:${bookCategory[item.id]} ${bookXPs[item.id]}`
        event.server.runCommandSilent(command);
        item.count--
    }
})
