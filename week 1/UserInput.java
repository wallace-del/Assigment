
import java.util.Scanner; // Import Scanner class for input

// This is a program to collect and display user input
public class UserInput {
    public static void main(String[] args) {
        
        // Create Scanner object
        Scanner input = new Scanner(System.in);
        
        // Declare variables
        float height;
        double bankBalance;
        String phoneNumber;
        
        // User to Enter his/her height
        System.out.print("Enter your height (in meters): ");
        height = input.nextFloat();
        
        // User to Enter his/her bank balance
        System.out.print("Enter your bank balance (in KSh): ");
        bankBalance = input.nextDouble();
        
        // User to Enter his/her phone number
        System.out.print("Enter your phone number: ");
        phoneNumber = input.next(); // Using String to avoid issues
        
        // Displaying entered details
        System.out.println("\n--- User Details ---");
        System.out.println("Height: " + height + " meters");
        System.out.println("Bank Balance: KSh " + bankBalance);
        System.out.println("Phone Number: " + phoneNumber);
        
        // Close scanner
        input.close();
    }
}