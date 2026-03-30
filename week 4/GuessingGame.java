import java.util.Scanner;
import java.util.Random;

public class GuessingGame {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        int secretNumber = rand.nextInt(20) + 1; // Generates number between 1 and 20
        int guess = 0;
        int attempts = 0;

        System.out.println("Guess a number between 1 and 20:");

        // Looping until correct guess
        while (guess != secretNumber) {
            System.out.print("Enter your guess: ");
            guess = input.nextInt();
            attempts++;

            if (guess > secretNumber) {
                System.out.println("Too high!");
            } else if (guess < secretNumber) {
                System.out.println("Too low!");
            } else {
                System.out.println("Congratulations!");
                System.out.println("You guessed the number in " + attempts + " attempts.");
            }
        }

        input.close();
    }
}