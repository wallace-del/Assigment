package week9.bankingsystem;

public class BankMain {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("AC001", "Alice", 5000);
        BankAccount account2 = new BankAccount("AC002", "Bob", 3000);

        account1.deposit(2000);
        account1.deposit(1000);
        account1.withdraw(2000);

        account2.deposit(500);
        account2.withdraw(1000);

        account1.displayAccountInfo();
        account2.displayAccountInfo();
    }
}