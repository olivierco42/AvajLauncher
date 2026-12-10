public abstract class Aircraft implements Flyable {
	protected long id;
	protected String name;
	Coordinates coordinates;
	//new les coordonates losange noir

	Aircraft(long p_id, String p_name, Coordinates p_coordinates) {
		this.id = p_id;
		this.name = p_name;
		this.coordinates = p_coordinates;
	}

	//@Overidde
	void updateConditions(WeatherTower p_tower) //WeatherTower *p_towe
	{

	}
}