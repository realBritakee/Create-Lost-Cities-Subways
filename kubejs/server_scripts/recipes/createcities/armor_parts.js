ServerEvents.recipes(event => {
	let armorPartRecipe = (input, output, firstMaterial, secondMaterial, thirdMaterial, blueprint) => {
		let slicedOutputName = output.split(":")[1]
		let incomplete_item = 'createcities:incomplete_' + slicedOutputName
		event.recipes.create.sequenced_assembly([
			Item.of(output).withChance(100.0)
		], input, [
			event.recipes.createDeploying(incomplete_item, [incomplete_item, blueprint]).keepHeldItem(),
			event.recipes.createDeploying(incomplete_item, [incomplete_item, firstMaterial]),
			event.recipes.createDeploying(incomplete_item, [incomplete_item, secondMaterial]),
			event.recipes.createDeploying(incomplete_item, [incomplete_item, thirdMaterial])
		]).transitionalItem(incomplete_item)
		.loops(4)
		.id('createcities:' + slicedOutputName + '_recipe')
	}

	armorPartRecipe('immersiveengineering:sheetmetal_iron', 'createcities:basic_armor_component', '#forge:ingots/copper', '#forge:rods/iron', '#forge:plates/iron', 'createcities:basic_armor_component_blueprint')
	armorPartRecipe('createcities:basic_armor_component', 'createcities:intermediate_armor_component', '#forge:ingots/gold', '#forge:rods/steel', '#forge:plates/steel', 'createcities:intermediate_armor_component_blueprint')
	armorPartRecipe('createcities:intermediate_armor_component', 'createcities:advanced_armor_component', '#forge:ingots/nickel', 'minecraft:netherite_scrap', '#forge:plates/steel', 'createcities:advanced_armor_component_blueprint')
})