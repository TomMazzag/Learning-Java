public class StringMethods {
    public static void main() {
        String newString = "This is a string";
        int stringLength = newString.length();

        System.out.printf("There are %d characters in the string\n %s\n", stringLength, newString);

        // indexOf will return the index of the first instance of a char
        int firstS = newString.indexOf("s");
        System.out.println(firstS);
        // can use lastIndex for the last occurrence

        // same toUpperCase and same toLowerCase as js
        // trim for removing whitespace
        // replace for replacing chars

        // Extra isEmpty method for if it's an empty string
        String emptyString = "";
        if (emptyString.isEmpty()) {
            System.out.println("String is empty");
        }

        // contains method for checking if string contains a char sequence
        // equals checks if two strs are equal
        // substring to extract part of a string

        splitEmailAndDomain("test.user@example.com");
    }

    private static void splitEmailAndDomain(String email) {
        int atSeperatorIndex = email.indexOf("@");
        String firstPart = email.substring(0, atSeperatorIndex);
        String domain = email.substring(atSeperatorIndex + 1);

        System.out.println("Email and domain: ");
        System.out.println(firstPart);
        System.out.println(domain + "\n");
    }
}
