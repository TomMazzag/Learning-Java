public class Main {
    public static void main(String[] args) {
        System.out.println("Running main method");
        Car testCar = new Car("Volkswagen", "Golf", "GTI");
        testCar.printCar();

        testCar.setPrice(20_000);
        testCar.logPrice();
    }
}