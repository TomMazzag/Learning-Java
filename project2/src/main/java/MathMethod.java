public class MathMethod {
    public MathMethod() {
        double pi = Math.PI;

        double TwoToPowerOfThree = Math.pow(2, 3);

        // Essentially the distance away from 0
        // If its negative turns it into the positive of the same number
        double absolute = Math.abs(-5);

        double squareRoot = Math.sqrt(9);

        // Also have ceil for rounding up, floor for round down
        double nearestWholeInt = Math.round(9.446);

        // Math.max same as js, same as .min

        System.out.println(hypotenuse(3, 4) + "cm");
    }

    public static double hypotenuse(double a, double b) {
        return Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
    }

    // varargs used here to pass a dynamic amount of double values into this method
    // This method can actually accept no arguments though
    static double average(double... numbers) {
        double sum = 0;

        for (double number : numbers) {
            sum += number;
        }

        return sum / numbers.length;
    }
}
