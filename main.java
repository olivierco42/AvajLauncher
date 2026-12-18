import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public static void main(String[] args) 
{
    AircraftFactory Factory = new AircraftFactory();
    ArrayList<Flyable> listFlyable = new ArrayList<Flyable>();
	try (BufferedReader br = new BufferedReader(new FileReader("scenario.txt"))) {
            String line;
            int i = 0;
            while ((line = br.readLine()) != null) {
                //System.out.println(line);
                String[] myArray = line.split(" ");
            
                //System.out.println(myArray[0]);
                //System.out.println(myArray[1]);
                //System.out.println(myArray[2]);
                //System.out.println(myArray[3]);
                //Factory.newAircraft(myArray[0], myArray[1], new Coordinates(Integer.parseInt(myArray[2]), Integer.parseInt(myArray[3]), Integer.parseInt(myArray[4])));
                listFlyable.add(Factory.newAircraft(myArray[0], myArray[1], new Coordinates(Integer.parseInt(myArray[2]), Integer.parseInt(myArray[3]), Integer.parseInt(myArray[4]))));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        WeatherTower weatherTower = new WeatherTower();
        //System.out.println(listFlyable.get(0));
        for (int i = 0; i < listFlyable.size(); i++) {
            //System.out.println(listFlyable.get(0).getClass().getSimpleName());
            weatherTower.register(listFlyable.get(i));
        }
        weatherTower.getWeather(new Coordinates(0, 0, 0));
	
	//Factory.newAircraft("Balloon", "Balloon", new Coordinates(0, 0, 0));
	//Factory.newAircraft("Balloon", "Balloon", new Coordinates(0, 0, 0));
	//Factory.newAircraft("Balloon", "Balloon", new Coordinates(0, 0, 0));
}