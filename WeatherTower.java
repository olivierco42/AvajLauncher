public class WeatherTower extends Tower {
	public String getWeather(Coordinates p_coordinates) {
		WeatherProvider.getProvider();
		return "test";
	}

	public void changeWeather() {

	}
}