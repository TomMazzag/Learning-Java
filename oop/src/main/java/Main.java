import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Running main method");
        Car golf = new Car("Volkswagen", "Golf", "GTI");
        golf.setPrice(20_000);
        Car polo = new Car("Volkswagen", "Polo");
        Car tiguan = new Car("Volkswagen", "Tiguan");

        // Static method below can be called from the class itself
        Car.logCarsCreated();
        System.out.println("\n");

        Car[] cars = {golf, polo, tiguan};
        Dealership dealership = new Dealership(cars);
        dealership.logAllVehicles();

        Bird robin = new Bird("Robin");
        robin.setLifespanInYears(2);
        robin.logFacts();

        Ferrari gto = new Ferrari("250", "GTO");
        gto.activateLaunchControl();
        gto.setEngine(12);

//        runtimePolymorphism();

        dealership.addCar(gto);
        System.out.println();
        dealership.logMostRecentVehicle();

//        ExceptionHandler.catchException();
    }

    /***
     * Animal can be of anytime that extends it
     * Example below takes an input of dog or cat and assigns it to animal
     */
    static void runtimePolymorphism() {
        Scanner scanner = new Scanner(System.in);
        Animal animal;

        System.out.print("Pick dog or bird: ");
        String choice = scanner.next();

        if (choice.equalsIgnoreCase("dog")) {
            animal = new Dog("Cockapoo");
            animal.move();
        }
        else if (choice.equalsIgnoreCase("bird")) {
            animal = new Bird("Robin");
            animal.move();
        }
    }
}