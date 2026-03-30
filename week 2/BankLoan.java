
import java.util.Scanner;

// Program to determine loan eligibility
public class BankLoan {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int age;
        double income;
        
        // User entering age and income
        System.out.print("Enter your age: ");
        age = input.nextInt();
        
        System.out.print("Enter your annual income (KSh): ");
        income = input.nextDouble();
        
        // Decision making
        if (age >= 21 && income >= 21000) {
            System.out.println("Congratulations you qualify for a loan.");
        } else {
            System.out.println("Unfortunately, we are unable to offer you a loan at this time.");
        }
        
        input.close();
    }
}