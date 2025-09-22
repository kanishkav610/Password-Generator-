// File: Main.java
import java.util.Scanner;

// Main class to start the Password Generator
public class Main {

    public static void main(String[] args) {
        // Create a Scanner to read input from the keyboard
        try (Scanner scanner = new Scanner(System.in)) {

            // Make a new PasswordGenerator and give it the scanner
            PasswordGenerator generator = new PasswordGenerator(scanner);

            // Run the program (shows the menu and options)
            generator.run();
        } // scanner will close automatically
    }
}
