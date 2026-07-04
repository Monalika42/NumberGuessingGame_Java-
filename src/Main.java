import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int randomNumber = random.nextInt(100) + 1; // number between 1 to 100
        int userGuess = 0;
        int attempts = 0;

        System.out.println("Welcome to Number Guessing Game!");
        System.out.println("I have picked a number between 1 to 100.");
        System.out.println("Try to guess it!\n");

        while (userGuess != randomNumber) {
            System.out.print("Enter your guess: ");
            userGuess = scanner.nextInt();
            attempts++;

            if (userGuess < randomNumber) {
                System.out.println("Too Low! Try again");
            } else if (userGuess > randomNumber) {
                System.out.println("Too High! Try again");
            } else {
                System.out.println("\nCongratulations! You guessed it!");
                System.out.println("The number was: " + randomNumber);
                System.out.println("Total attempts: " + attempts);
            }
        }

        scanner.close();
    }
}