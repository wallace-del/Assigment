
import java.util.Scanner;

// Program to calculate water bill based on usage
public class WaterBill {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int units;
        double bill;
        
        // Prompt user input
        System.out.print("Enter water units consumed: ");
        units = input.nextInt();
        
        // Validate input
        if (units < 0) {
            System.out.println("Invalid input! Units cannot be negative.");
        } else {
            
            // Calculate bill using if-else if
            if (units <= 30) {
                bill = units * 20;
            } else if (units <= 60) {
                bill = (30 * 20) + (units - 30) * 25;
            } else {
                bill = (30 * 20) + (30 * 25) + (units - 60) * 30;
            }
            
            // Display result with 2 decimal places
            System.out.printf("Total water bill: %.2f KES\n", bill);
        }
        
        input.close();
    }
}