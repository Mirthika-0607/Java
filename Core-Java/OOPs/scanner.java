// scanner is used to get the value from the user at runtime 
import java.util.Scanner; // import the Scanner class
public class scanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Create a Scanner object
        System.out.print("Enter your name: "); // Prompt the user to enter their name
        String name = sc.nextLine(); // Read the user input as a string
        System.out.println("Hello, " + name + "!"); // Output the user input
        sc.close(); // Close the scanner to prevent resource leaks
    }
}
// int - nextInt();
// double - nextDouble();
// float - nextFloat();
// char - next().charAt(0);
// String - nextLine();
// boolean - nextBoolean();
// long - nextLong();
// byte - nextByte();
// short - nextShort();