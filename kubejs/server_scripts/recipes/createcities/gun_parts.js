ServerEvents.recipes(event => {

	let gunPartRecipe = (input, output, specialMaterial, blueprint) => {
		let slicedOutputName = output.split(":")[1]
		let incomplete_item = 'createcities:incomplete_' + slicedOutputName
		event.recipes.create.sequenced_assembly([
			Item.of(output).withChance(100.0)
		], input, [
			event.recipes.createDeploying(incomplete_item, [incomplete_item, blueprint]).keepHeldItem(),
			event.recipes.createDeploying(incomplete_item, [incomplete_item, '#forge:rods/steel']),
			event.recipes.createDeploying(incomplete_item, [incomplete_item, '#forge:plates/steel']),
			event.recipes.createDeploying(incomplete_item, [incomplete_item, 'createbigcannons:recoil_spring']),
			event.recipes.createDeploying(incomplete_item, [incomplete_item, 'immersiveengineering:component_steel']),
			event.recipes.createDeploying(incomplete_item, [incomplete_item, specialMaterial])
		]).transitionalItem(incomplete_item)
		.loops(4)
		.id('createcities:' + slicedOutputName + '_recipe')
	}
	
	let attachmentRecipe = (input, output, specialMaterial, blueprint) => {
		let slicedOutputName = output.split(":")[1]
		let incomplete_item = 'createcities:incomplete_' + slicedOutputName
		event.recipes.create.sequenced_assembly([
			Item.of(output).withChance(100.0)
		], input, [
			event.recipes.createDeploying(incomplete_item, [incomplete_item, blueprint]).keepHeldItem(),
			event.recipes.createDeploying(incomplete_item, [incomplete_item, '#forge:rods/steel']),
			event.recipes.createDeploying(incomplete_item, [incomplete_item, '#forge:plates/steel']),
			event.recipes.createDeploying(incomplete_item, [incomplete_item, 'immersiveengineering:component_steel']),
			event.recipes.createDeploying(incomplete_item, [incomplete_item, specialMaterial])
		]).transitionalItem(incomplete_item)
		.loops(1)
		.id('createcities:' + slicedOutputName + '_recipe')
	}

	gunPartRecipe('apocalypsenow:cardboard_box', 'createcities:pistol_assembly_parts', '#forge:ingots/iron', 'createcities:pistol_assembly_parts_blueprint')
	gunPartRecipe('apocalypsenow:cardboard_box', 'createcities:smg_assembly_parts', '#forge:ingots/iron', 'createcities:smg_assembly_parts_blueprint')
	gunPartRecipe('apocalypsenow:cardboard_box', 'createcities:shotgun_assembly_parts', '#forge:ingots/steel', 'createcities:shotgun_assembly_parts_blueprint')
	gunPartRecipe('apocalypsenow:cardboard_box', 'createcities:rifle_assembly_parts', '#forge:ingots/steel', 'createcities:rifle_assembly_parts_blueprint')
	gunPartRecipe('apocalypsenow:cardboard_box', 'createcities:sniper_assembly_parts', 'minecraft:netherite_scrap', 'createcities:sniper_assembly_parts_blueprint')
	gunPartRecipe('apocalypsenow:cardboard_box', 'createcities:hmg_assembly_parts', 'minecraft:netherite_scrap', 'createcities:hmg_assembly_parts_blueprint')
	gunPartRecipe('apocalypsenow:cardboard_box', 'createcities:special_assembly_parts', 'minecraft:netherite_scrap', 'createcities:special_assembly_parts_blueprint')

	attachmentRecipe('apocalypsenow:cardboard_box', 'createcities:attachment_assembly_parts', 'createcities:rubber', 'createcities:attachment_assembly_parts_blueprint')
})