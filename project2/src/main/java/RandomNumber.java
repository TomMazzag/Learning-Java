import java.util.Random;

public class RandomNumber {
    private int min;
    private int max;

    /**
     * Max number in this case is inclusive
     */
    public RandomNumber(int min, int max) {
        this.min = min;
        this.max = max;
    }

    public int generateNewNumber() {
        Random random = new Random();
        int number;
        // Max integer has to be +1 because it's exclusive of the max
        // Min is inclusive
        number = random.nextInt(min, max + 1);
        return number;
    }
}
