import java.util.List;
import java.util.ArrayList;

public class AircraftFactory {
	private long nextId = 0;
	public Flyable newAircraft(String p_type, String p_name, Coordinates p_coordinates) {
		switch(p_type) {
			case "Balloon":
				this.nextId += 1;
				System.out.println(this.nextId);
				return new Ballon(nextId, p_name, p_coordinates);
			case "JetPlane":
				this.nextId += 1;
				return new JetPlane(nextId, p_name, p_coordinates);
			case "Helicopter":
				this.nextId += 1;
				return new Helicopter(nextId, p_name, p_coordinates);			
		}
		return new Helicopter(0, p_name, p_coordinates);
	}
}