import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionHandler {
    public static void catchException() {
        // Try with resources below will automatically close the scanner
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a number to divide 10 by: ");
            int divBy = scanner.nextInt();
            System.out.println(divBy / 0);
        } catch (InputMismatchException e) {
            System.out.println("Entered value is a string not a number, please try again");
            catchException();
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: you cannot divide by 0");
        } catch (Exception e) {
            System.out.println("Unexpected error received");
        }
    }
}
