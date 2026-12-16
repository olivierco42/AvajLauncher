public abstract class Aircraft implements Flyable {
	protected long id;
	protected String name;
	protected String type;
	Coordinates coordinates;
	//new les coordonates losange noir

	//public String getName();

	public String getName() {
		return this.name;
	}

	public long getID() {
		return this.id;
	}

	public String getType() {
		return this.type;
	}

	Aircraft(String p_type, long p_id, String p_name, Coordinates p_coordinates) { //a mettre en protected
		this.type = p_type;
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