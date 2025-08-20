package View;

public class ApplicationView {

    public void showMainMenu() {
        System.out.println("\n===== Welcome to ANT-ZON E-Commerce =====");
        System.out.println("1. Enter Company Selection");
        System.out.println("2. Exit");
        System.out.print("Choose an option: ");
    }

    public void showExitMessage() {
        System.out.println("Exiting application. Thank you for using ANT-ZON!");
    }

    public void showInvalidOption() {
        System.out.println("Invalid option. Please choose again.");
    }

    public void showInvalidInputFormat() {
        System.out.println("Input must be a number. Try again.");
    }
}
