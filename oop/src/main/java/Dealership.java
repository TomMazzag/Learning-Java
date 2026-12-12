public class Dealership {
    Car[] cars;

    public Dealership(Car[] cars) {
        this.cars = cars;
    }

    public void logAllVehicles() {
        System.out.println("Dealership Vehicles:");
        for (Car car : cars) {
            System.out.print("• " + car.createVehicleString() + "\n");
        }
    }
}
