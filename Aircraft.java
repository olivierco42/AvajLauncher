public abstract class Aircraft implements Flyable {
	protected long id;
	protected String name;
	Coordinates coordinates;
	//new les coordonates losange noir

	Aircraft(long p_id, String p_name, Coordinates p_coordinates) { //a mettre en protected
		this.id = p_id;
		this.name = p_name;
		this.coordinates = p_coordinates;
	}
	
	public void registerTower(WeatherTower p_tower) {
		
	}


	//@Override
	//public void updateConditions() //WeatherTower *p_tower
	//{
//
	//}
}