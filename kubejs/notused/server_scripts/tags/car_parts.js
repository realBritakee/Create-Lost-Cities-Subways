ServerEvents.tags('item', event => {
	event.add('dragnvehicles:wheels', 'dragnvehicles:wheel')
	event.add('dragnvehicles:wheels', 'dragnvehicles:sports_wheel')

	event.add('createcities:car_bodies', 'dragnvehicles:car_body')
	event.add('createcities:car_bodies', 'dragnvehicles:classic_body')
	event.add('createcities:car_bodies', 'dragnvehicles:suv_body')
	event.add('createcities:car_bodies', 'dragnvehicles:sport_car_body')
	event.add('createcities:car_bodies', 'dragnvehicles:truck_body')
	event.add('createcities:car_bodies', 'dragnvehicles:motorcycle_body')
	
	event.add('createcities:cars', 'dragnvehicles:car')
	event.add('createcities:cars', 'dragnvehicles:classic')
	event.add('createcities:cars', 'dragnvehicles:suv')
	event.add('createcities:cars', 'dragnvehicles:sport_car')
	event.add('createcities:cars', 'dragnvehicles:truck')
	event.add('createcities:cars', 'dragnvehicles:motorcycle')
	
	event.add('createcities:engines', 'createdieselgenerators:diesel_engine')
	event.add('createcities:engines', 'createdieselgenerators:large_diesel_engine')
	event.add('createcities:engines', 'createdieselgenerators:huge_diesel_engine')
	
	event.add('createcities:vehicle_fuels', 'immersiveengineering:biodiesel_bucket')
	event.add('createcities:vehicle_fuels', 'createdieselgenerators:biodiesel_bucket')
	event.add('createcities:vehicle_fuels', 'createdieselgenerators:diesel_bucket')
	event.add('createcities:vehicle_fuels', 'createdieselgenerators:gasoline_bucket')
})