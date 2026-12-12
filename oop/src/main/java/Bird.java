// Use extends for inheritance
public class Bird extends Animal {
    Bird(String name) {
        // Super keyword allows you to pass arguments to the parent
        super(name);
        setCanFly(true);
    }

    // This overrides the move method in the animal class
    @Override
    public void move() {
        System.out.println("This bird is flying");
    }
}
