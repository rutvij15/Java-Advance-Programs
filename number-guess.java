import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    static void humanGuesses() {
        int number = rand.nextInt(100) + 1;
        int attempts = 0;
        System.out.println("I have chosen a number between 1 and 100. Try to guess it!");
        while (true) {
            System.out.print("Your guess: ");
            int guess = sc.nextInt();
            attempts++;
            if (guess < number) {
                System.out.println("Too low!");
            } else if (guess > number) {
                System.out.println("Too high!");
            } else {
                System.out.println("🎉 Correct! You guessed it in " + attempts + " attempts.");
                break;
            }
        }
    }

    static void aiGuesses() {
        System.out.println("Think of a number between 1 and 100. I will guess it!");
        int low = 1, high = 100;
        int attempts = 0;
        String feedback = "";
        while (!feedback.equals("c")) {
            if (low > high) {
                System.out.println("Hmm, seems like something went wrong!");
                break;
            }
            int guess = (low + high) / 2;
            System.out.print("Is " + guess + " too high (h), too low (l), or correct (c)? ");
            feedback = sc.next().toLowerCase();
            attempts++;
            if (feedback.equals("h")) {
                high = guess - 1;
            } else if (feedback.equals("l")) {
                low = guess + 1;
            }
        }
        System.out.println("✅ I guessed your number in " + attempts + " attempts!");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Number Guessing Game ===");
            System.out.println("1) You guess");
            System.out.println("2) AI guesses");
            System.out.println("3) Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                humanGuesses();
            } else if (choice == 2) {
                aiGuesses();
            } else if (choice == 3) {
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
        System.out.println("Thanks for playing!");
    }
}
