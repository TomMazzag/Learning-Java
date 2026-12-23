public class Main {
    public static void main(String[] args) {
        String fileContent = """
                This is some example file content
                This content stretches over multiple lines
                """;
        FileHandler.writeFile("test.txt", fileContent);

        FileHandler.readFile("test.txt");
    }
}
