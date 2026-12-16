import java.util.List;
import java.util.ArrayList;

public class AircraftFactory {
	private long nextId = 0;
	public Flyable newAircraft(String p_type, String p_name, Coordinates p_coordinates) {
		switch(p_type) {
			case "Balloon":
				this.nextId += 1;
				return new Ballon(p_type, nextId, p_name, p_coordinates);
			case "JetPlane":
				this.nextId += 1;
				return new JetPlane(p_type, nextId, p_name, p_coordinates);
			case "Helicopter":
				this.nextId += 1;
				return new Helicopter(p_type, nextId, p_name, p_coordinates);
		}
			return new Helicopter(p_type, 0, p_name, p_coordinates); //a revoir
	}
}