import java.util.Scanner;

public class ATMWithdrawal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double balance, withdraw;

        // Enter initial account balance
        System.out.print("Enter your account balance: ");
        balance = input.nextDouble();

        // Continuing to withdraw until balance is depleted
        while (balance > 0) {
            System.out.print("Enter amount to withdraw: ");
            withdraw = input.nextDouble();

            balance = balance - withdraw;

            System.out.println("Remaining balance: " + balance);
        }

        System.out.println("Transaction stopped. Insufficient balance.");

        input.close();
    }
}