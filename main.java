import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public static void main(String[] args) 
{
	try (BufferedReader br = new BufferedReader(new FileReader("scenario.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
	AircraftFactory Factory = new AircraftFactory();
	Factory.newAircraft("Balloon", "Balloon", new Coordinates(0, 0, 0));
	Factory.newAircraft("Balloon", "Balloon", new Coordinates(0, 0, 0));
	Factory.newAircraft("Balloon", "Balloon", new Coordinates(0, 0, 0));
}