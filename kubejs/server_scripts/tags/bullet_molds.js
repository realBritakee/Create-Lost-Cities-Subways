ServerEvents.tags('item', event => {
	let molds = [
		'createcities:mold_bullet_casing_9mm',
		'createcities:mold_bullet_casing_45acp',
		'createcities:mold_bullet_casing_ae50',
		'createcities:mold_bullet_casing_12g',
		'createcities:mold_bullet_casing_556x45',
		'createcities:mold_bullet_casing_762x39',
		'createcities:mold_bullet_casing_338',
		'createcities:mold_bullet_casing_308',
		'createcities:mold_bullet_casing_50bmg'
	]

	molds.forEach((mold) => {
		event.add('forge:bullet_molds', mold)
    });
})