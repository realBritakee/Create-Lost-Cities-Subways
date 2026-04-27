StartupEvents.registry('item', event => {
	
	// Just a display item for advancement
	event.create('createcities:advancement_suburb_residential')
		.texture('createcities:item/advancement_suburb_residential') 
		.maxStackSize(1)
		.rarity('common')
		
	event.create('createcities:advancement_highrise_office')
		.texture('createcities:item/advancement_highrise_office') 
		.maxStackSize(1)
		.rarity('common')
		
	event.create('createcities:advancement_highrise_residential')
		.texture('createcities:item/advancement_highrise_residential') 
		.maxStackSize(1)
		.rarity('common')
		
	event.create('createcities:advancement_highrise_hotel')
		.texture('createcities:item/advancement_highrise_hotel') 
		.maxStackSize(1)
		.rarity('common')
		
	event.create('createcities:advancement_retail_district')
		.texture('createcities:item/advancement_retail_district') 
		.maxStackSize(1)
		.rarity('common')
		
	event.create('createcities:advancement_wasteland')
		.texture('createcities:item/advancement_wasteland') 
		.maxStackSize(1)
		.rarity('common')
		
	event.create('createcities:horde_calendar')
		.texture('createcities:item/horde_calendar') 
		.maxStackSize(1)
		.rarity('common')
		
	event.create('createcities:survivor_radar')
		.texture('createcities:item/survivor_radar') 
		.maxStackSize(1)
		.rarity('common')
})

ItemEvents.modification(event => {
	
	event.modify('immersiveengineering:glider', item => { 
		item.setMaxDamage(320.0)
	})

})