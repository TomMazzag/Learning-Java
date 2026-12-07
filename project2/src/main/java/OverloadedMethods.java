/**
 * Methods that share the same name but different params
 */
public class OverloadedMethods {
    public static void main(String[] args) {
        System.out.println(add(1, 2, 3));
    }

    // When methods share the same name but different params they are separated by unique signatures

    static double add(double a, double b) {
        return a + b;
    }

    static double add(double a, double b, double c) {
        return a + b + c;
    }
}
