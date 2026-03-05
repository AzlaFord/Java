import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Driveable[] vehicles = {new Car(500),new Bike(50)};
        vehicles[1].drive(522);
        vehicles[1].stop();
        vehicles[0].drive(22);
        vehicles[0].stop();
    }
}