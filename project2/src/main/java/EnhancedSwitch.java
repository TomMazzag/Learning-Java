public class EnhancedSwitch {
    public static void main(String[] args) {
        String dayOfWeek = "Monday";

        // Enhanced switch means you don't have to keep adding break statements
        // Also allows for multiple cases on the same line
        // Available from java14
        switch(dayOfWeek) {
            case "Monday", "Tuesday", "Wednesday" -> System.out.println("Day is a weekday");
            case "Saturday" -> System.out.println("It is the weekend");
            default -> System.out.println("Day not found");
        }
    }
}
