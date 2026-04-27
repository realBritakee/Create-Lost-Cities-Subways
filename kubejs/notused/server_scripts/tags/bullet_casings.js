ServerEvents.tags('item', event => {
	let casings = [
		'createcities:bullet_casing_9mm',
		'createcities:bullet_casing_45acp',
		'createcities:bullet_casing_ae50',
		'createcities:bullet_casing_12g',
		'createcities:bullet_casing_556x45',
		'createcities:bullet_casing_762x39',
		'createcities:bullet_casing_338',
		'createcities:bullet_casing_308',
		'createcities:bullet_casing_50bmg'
	]

	casings.forEach((casing) => {
		event.add('forge:bullet_casings', casing)
    });
})