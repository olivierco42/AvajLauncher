public interface Flyable {
	//protected WeatherTower weatherTower;

	public abstract void updateConditions();
	public void registerTower(WeatherTower p_tower); //WeatherTower* p_tower
	public abstract String getName();
	public abstract long getID();
	public abstract String getType();
//
	//String getName() {
	//	return name;
	//}
}