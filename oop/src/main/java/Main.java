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
    }
}