import java.io.FileWriter;
import java.io.IOException;

public class filewriter {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("content.txt"); // overwrites existing content
            writer.write("Hello, this is a test.\n");
            writer.write("This content is written using Java.\n");
            writer.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
