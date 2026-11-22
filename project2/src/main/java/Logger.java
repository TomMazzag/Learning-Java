public class Logger {
    public static void printf() {
        String name = "Arthur";
        int age = 40;

        boolean isEmployed = true;
        String isEmployedString = isEmployed ? "employed" : "not employed";

        // [flags][width][.precision]conversion
        System.out.printf("Hello %s\n", name);
        System.out.printf("You are %d and %s\n", age, isEmployedString);

        double price1 = 9.99;

        // Below statement will round price to 10.0
        System.out.printf("%.1f\n", price1);

        // Below will round to 3 digits - 9.990
        System.out.printf("%.3f\n", price1);

        double price2 = 10000;
        // Adds thousands seperator with a comma
        System.out.printf("%,.0f\n\n", price2);
    }
}
