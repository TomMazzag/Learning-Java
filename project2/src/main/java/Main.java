import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency = '£';
        double total;

        System.out.print("What item would you like to buy?: ");
        item = scanner.nextLine();
        while(item.isEmpty()) {
            System.out.print("You didn't enter an item, what item would you like to buy?: ");
            item = scanner.nextLine();
        }

        System.out.print("What is the price for each?: ");
        price = scanner.nextDouble();

        System.out.print("How many would you like?: ");
        quantity = scanner.nextInt();

        total = price * quantity;

        String multipleItem = quantity > 1 ? "'s" : "";
        item += multipleItem;

        if(quantity > 5) {
            System.out.println("You will receive a 5% discount for buying more than 5 " + item);
            total *= 0.95;
        }

        System.out.println("\nYou bought " + quantity + " " + item + " for");
        System.out.println("Total: " + currency + total);

        scanner.close();
    }
}
