public class Car {
    String make;
    String model;
    String variant;
    double price;

    public Car(String make, String model, String variant) {
        this.make = make;
        this.model = model;
        this.variant = variant;
    }

    void printCar() {
        System.out.printf("Your car is a %s %s %s\n", make, model, variant);
    }

    void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void logPrice() {
        System.out.printf("Price: £%,.2f", getPrice());
    }
}
