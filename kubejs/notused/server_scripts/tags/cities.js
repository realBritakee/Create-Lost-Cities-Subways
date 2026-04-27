ServerEvents.tags('worldgen/biome', event => {
	
	event.add('createcities:suburb_residential', 'biomesoplenty:shrubland')
	event.add('createcities:suburb_residential', 'biomesoplenty:grassland')

	event.add('createcities:highrise_office', 'minecraft:plains')
	event.add('createcities:highrise_office', 'minecraft:sunflower_plains')
	event.add('createcities:highrise_office', 'biomesoplenty:orchard')
	event.add('createcities:highrise_office', 'biomesoplenty:pasture')
	event.add('createcities:highrise_office', 'biomesoplenty:prairie')
	event.add('createcities:highrise_office', 'biomesoplenty:lavender_field')
	event.add('createcities:highrise_office', 'biomesoplenty:mediterranean_forest')
	event.add('createcities:highrise_office', 'biomesoplenty:woodland')
	event.add('createcities:highrise_office', 'biomesoplenty:old_growth_woodland')

	event.add('createcities:highrise_hotel', 'biomesoplenty:rainforest')
	event.add('createcities:highrise_hotel', 'biomesoplenty:rocky_rainforest')
	event.add('createcities:highrise_hotel', 'biomesoplenty:scrubland')
	event.add('createcities:highrise_hotel', 'biomesoplenty:tropics')
	event.add('createcities:highrise_hotel', 'biomesoplenty:floodplain')
	event.add('createcities:highrise_hotel', 'biomesoplenty:lush_desert')
	event.add('createcities:highrise_hotel', 'biomesoplenty:lush_savanna')
	
	event.add('createcities:highrise_residential', 'minecraft:taiga')
	event.add('createcities:highrise_residential', 'minecraft:old_growth_pine_taiga')
	event.add('createcities:highrise_residential', 'minecraft:old_growth_spruce_taiga')
	event.add('createcities:highrise_residential', 'biomesoplenty:field')
	event.add('createcities:highrise_residential', 'biomesoplenty:forested_field')
	event.add('createcities:highrise_residential', 'biomesoplenty:coniferous_forest')
	event.add('createcities:highrise_residential', 'biomesoplenty:fir_clearing')
	event.add('createcities:highrise_residential', 'biomesoplenty:maple_woods')

	event.add('createcities:retail_district', 'minecraft:snowy_plains')
	event.add('createcities:retail_district', 'minecraft:snowy_taiga')
	event.add('createcities:retail_district', 'biomesoplenty:cold_desert')
	event.add('createcities:retail_district', 'biomesoplenty:tundra')
	event.add('createcities:retail_district', 'biomesoplenty:dead_forest')
	event.add('createcities:retail_district', 'biomesoplenty:snowy_fir_clearing')
	event.add('createcities:retail_district', 'biomesoplenty:snowy_coniferous_forest')
	event.add('createcities:retail_district', 'biomesoplenty:snowy_maple_woods')

	
	event.add('createcities:scattered_blacklist', "minecraft:desert")
	event.add('createcities:scattered_blacklist', "minecraft:stony_shore")
	event.add('createcities:scattered_blacklist', "biomesoplenty:wasteland")
	event.add('createcities:scattered_blacklist', "biomesoplenty:volcano")
	event.add('createcities:scattered_blacklist', "biomesoplenty:volcanic_plains")
	event.add('createcities:scattered_blacklist', "biomesoplenty:hot_springs")
	event.add('createcities:scattered_blacklist', "biomesoplenty:redwood_forest")
	event.add('createcities:scattered_blacklist', "biomesoplenty:cold_desert")

	
	/*
	event.add('createcities:wasteland', 'minecraft:wooded_badlands')
	event.add('createcities:wasteland', 'minecraft:badlands')
	event.add('createcities:wasteland', 'biomesoplenty:wasteland')
	*/
})