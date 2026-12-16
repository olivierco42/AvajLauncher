import java.util.List;
import java.util.ArrayList;

public class Tower {
	private List<Flyable> observers = new ArrayList<Flyable>(); //private List<Flyable*> observers; 
	//stoque les instance de fly via register
	//losange blanc pointant vers flyable

	public void register(Flyable p_flyable) { //Flyable* p_flyable
		System.out.println("Tower says: " + p_flyable.getType() + "#" + p_flyable.getName() + "(" + p_flyable.getID() + ")" + " registered to weather tower.");
		observers.add(p_flyable);
	}

	public void unregister(Flyable p_flyable) { //Flyable* p_flyable
		observers.remove(p_flyable);
	}

	protected void conditionChande() {
		
	}
}