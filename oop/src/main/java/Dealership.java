import java.util.ArrayList;
import java.util.Arrays;

public class Dealership {
    ArrayList<Car> cars = new ArrayList<>();

    public Dealership(Car... cars) {
        this.cars.addAll(Arrays.asList(cars));
    }

    public void logAllVehicles() {
        System.out.println("Dealership Vehicles:");
        for (Car car : cars) {
            System.out.print("• " + car.createVehicleString() + "\n");
        }
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void logMostRecentVehicle() {
        Car mostRecent = cars.getLast();
        System.out.println("Last vehicle added to dealership:");
        System.out.print("• " + mostRecent.createVehicleString() + "\n");
    }
}
