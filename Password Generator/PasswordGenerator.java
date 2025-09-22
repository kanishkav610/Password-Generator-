
import java.util.Random;
import java.util.Scanner;

// Handles the menu, user input and password creation
public class PasswordGenerator {

    private PasswordPool pool;
    private final Scanner scanner;

    // Constructor – get the Scanner from Main
    public PasswordGenerator(Scanner scanner) {
        this.scanner = scanner;
    }

    // Makes a random password from the chosen character pool
    private SecurePassword generatePassword(int length) {
        String characters = pool.getPool();
        StringBuilder pass = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            pass.append(characters.charAt(index));
        }
        return new SecurePassword(pass.toString());
    }

    // Show the menu until the user picks “4 - Exit”
    public void run() {
        System.out.println("Welcome to SecurePass Generator!");
        String choice = "";
        while (!choice.equals("4")) {
            printMenu();
            choice = scanner.next();

            switch (choice) {
                case "1" -> createPassword();    // make a password
                case "2" -> checkPassword();     // check strength
                case "3" -> showTips();          // show tips
                case "4" -> System.out.println("Thank you for using SecurePass. Goodbye!");
                default -> System.out.println("Invalid choice, please try again.");
            }
        }
    }

    // Prints the main menu options
    private void printMenu() {
        System.out.println("\n1 - Generate Password");
        System.out.println("2 - Check Password Strength");
        System.out.println("3 - Password Tips");
        System.out.println("4 - Exit");
        System.out.print("Enter choice: ");
    }

    // Ask user for options, create password and show it
    private void createPassword() {
        boolean useUpper  = askYesNo("Include uppercase letters?");
        boolean useLower  = askYesNo("Include lowercase letters?");
        boolean useDigits = askYesNo("Include numbers?");
        boolean useSymbols= askYesNo("Include symbols?");

        if (!useUpper && !useLower && !useDigits && !useSymbols) {
            System.out.println("You must select at least one character type!");
            return;
        }

        System.out.print("Enter desired password length: ");
        int length = scanner.nextInt();

        pool = new PasswordPool(useUpper, useLower, useDigits, useSymbols);
        SecurePassword password = generatePassword(length);

        System.out.println("Generated Password -> " + password);
    }

    // Check strength of a password the user types
    private void checkPassword() {
        System.out.print("Enter password to check: ");
        String input = scanner.next();
        SecurePassword password = new SecurePassword(input);
        System.out.println(password.getStrengthMessage());
    }

    // Show some quick password security tips
    private void showTips() {
        System.out.println("""
                - Use at least 8 characters (16 is better)
                - Include uppercase, lowercase, numbers, and symbols
                - Avoid repeated characters and common words
                - Do not reuse passwords across sites
                - Avoid personal info (names, birthdays, etc.)
                """);
    }

    // Simple yes/no question helper
    private boolean askYesNo(String question) {
        String answer;
        do {
            System.out.print(question + " (yes/no): ");
            answer = scanner.next();
        } while (!answer.equalsIgnoreCase("yes") && !answer.equalsIgnoreCase("no"));
        return answer.equalsIgnoreCase("yes");
    }
}