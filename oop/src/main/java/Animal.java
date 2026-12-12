public abstract class Animal {
    private int lifespanInYears;
    private boolean canFly;
    String name;

    public Animal(String name) {
        this.name = name;
    }

    public void setLifespanInYears(int lifespanInYears) {
        this.lifespanInYears = lifespanInYears;
    }

    public void setCanFly(boolean canFly) {
        this.canFly = canFly;
    }

    abstract public void move();

    public void logFacts() {
        String flies = canFly ? "flies" : "cant fly";
        System.out.printf("\nThis animal lives to %d and %s\n", lifespanInYears, flies);
    }
}
