public class Ferrari extends Car implements SportsCar {
    private boolean launchControlActive = false;

    public Ferrari(String model, String variant) {
        super("Ferrari", model, variant);
    }

    @Override
    public void activateLaunchControl() {
        launchControlActive = true;
        System.out.println("Launch control activated");
    }
}
