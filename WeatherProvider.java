public class WeatherProvider {
	static public WeatherProvider weatherProvider;
	protected String[] weather = {"RAIN", "FOG", "SUN", "SNOW"};

	protected WeatherProvider() { 

	}

	static public WeatherProvider getProvider() {
		if (weatherProvider == null) 
			weatherProvider = new WeatherProvider(); 

		return weatherProvider;
	}

	String getCurrentWeather(Coordinates p_coordinates)
	{
		//Coordinates coodinatesData<Liste>= new Coordinates;
		return weather[(int)(4 * Math.random())];
	}
}