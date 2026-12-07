public class TwoDimensionalArray {
    static void printTwoDimensionalArray() {
        String[] fruits = {"apple", "orange", "banana"};
        String[] veg = {"potato", "onion", "carrot"};
        String[] meats = {"chicken", "beef", "pork"};

        String[][] shoppingBasket = {fruits, veg, meats};

        for (String[] categories : shoppingBasket) {
            for (String food : categories) {
                System.out.print(food + " ");
            }
            System.out.println();
        }
    }
}
