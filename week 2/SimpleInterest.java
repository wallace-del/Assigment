
import java.util.Scanner;

// Program to calculate simple interest
public class SimpleInterest {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        double principal, rate, time, interest;
        
        // User to enter principal, rate and time
        System.out.print("Enter principal amount: ");
        principal = input.nextDouble();
        
        System.out.print("Enter rate: ");
        rate = input.nextDouble();
        
        System.out.print("Enter time: ");
        time = input.nextDouble();
        
        // Calculating simple interest
        interest = (principal * rate * time) / 100;
        
        // Outputing the result
        System.out.println("Simple Interest: " + interest);
        
        input.close();
    }
}