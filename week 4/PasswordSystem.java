import java.util.Scanner;

public class PasswordSystem {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String password;

        // Do-while loop
        do {
            System.out.print("Enter password: ");
            password = input.nextLine();

            if (!password.equals("1234")) {
                System.out.println("Incorrect password. Try again.");
            }

        } while (!password.equals("1234"));

        System.out.println("Access Granted");

        input.close();
    }
}