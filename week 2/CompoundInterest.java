
import java.util.Scanner;

// Program to calculate compound interest
public class CompoundInterest {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        double principal, rate, time, amount, compoundInterest;
        
        // User to enter principal, rate and time
        System.out.print("Enter principal amount: ");
        principal = input.nextDouble();
        
        System.out.print("Enter rate: ");
        rate = input.nextDouble();
        
        System.out.print("Enter time: ");
        time = input.nextDouble();
        
        // Calculating compound interest
        amount = principal * Math.pow((1 + rate / 100), time);
        compoundInterest = amount - principal;
        
        // Outputing the result
        System.out.println("Compound Interest: " + compoundInterest);
        
        input.close();
    }
}