StartupEvents.registry('item', event => {
	
	event.create('createcities:police_badge')
		.texture('createcities:item/police_badge') 
		.maxStackSize(1)
		.rarity('common')
		
	event.create('createcities:outlaw_badge')
		.texture('createcities:item/outlaw_badge') 
		.maxStackSize(1)
		.rarity('uncommon')
		
	event.create('createcities:army_badge')
		.texture('createcities:item/army_badge') 
		.maxStackSize(1)
		.rarity('rare')
		
	event.create('createcities:special_forces_badge')
		.texture('createcities:item/special_forces_badge') 
		.maxStackSize(1)
		.rarity('epic')
		
	event.create('createcities:elite_special_forces_badge')
		.texture('createcities:item/elite_special_forces_badge') 
		.maxStackSize(1)
		.rarity('epic')
		
	event.create('createcities:medic_badge')
		.texture('createcities:item/medic_badge') 
		.maxStackSize(1)
		.rarity('uncommon')
		
	event.create('createcities:chef_badge')
		.texture('createcities:item/chef_badge') 
		.maxStackSize(1)
		.rarity('uncommon')
		
	event.create('createcities:miner_badge')
		.texture('createcities:item/miner_badge') 
		.maxStackSize(1)
		.rarity('rare')
})