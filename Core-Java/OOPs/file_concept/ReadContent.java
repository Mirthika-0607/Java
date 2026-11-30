import java.util.*;
import java.io.*;

public class ReadContent {
    public static void main(String[] args) {
        File f = new File("content.txt");
        try (Scanner reader = new Scanner(f)) {
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
