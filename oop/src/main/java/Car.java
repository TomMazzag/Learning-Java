public class Car {
    private String make;
    private String model;
    private String variant;
    private double price;
    private static int carsCreatedCount;
    private Engine engine;

    public Car(String make, String model) {
        this(make, model, "");
    }
    public Car(String make, String model, String variant) {
        this.make = make;
        this.model = model;
        this.variant = variant;
        carsCreatedCount++;
    }

    @Override
    public String toString() {
        return createVehicleString();
    }

    void printCar() {
        System.out.printf("Your car is a %s\n", createVehicleString());
    }

    void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cant be negative");
        }
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void logPrice() {
        System.out.printf("Price: £%,.2f", getPrice());
    }

    public String createVehicleString() {
            return make + " " + model + " " + variant;
    }

    static void logCarsCreated() {
        System.out.printf("Total cars created: %d", carsCreatedCount);
    }

    public void setEngine(int cylinders) {
        this.engine = new Engine(cylinders);
    }
}
