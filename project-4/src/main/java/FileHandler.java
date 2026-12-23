import java.io.*;

public class FileHandler {
    static String BASE_FILE_PATH = "./project-4/build/";

    static void writeFile(String fileName, String content) {
        try (FileWriter writer = new FileWriter(BASE_FILE_PATH + fileName)) {
            writer.write(content);
            System.out.println("File has been written");
        } catch (FileNotFoundException e) {
            System.out.println("Could not locate current file location");
        } catch (IOException e) {
            System.out.println("Could not write file");
        }
    }

    static void readFile(String fileName) {
        System.out.println("Reading file " + fileName);
        try (BufferedReader reader = new BufferedReader(new FileReader(BASE_FILE_PATH + fileName))) {
            System.out.println("File found \n");

            String line;
            while((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not locate file");
        } catch (IOException e) {
            System.out.println("Unknown error occurred whilst reading file");
        }

    }
}
