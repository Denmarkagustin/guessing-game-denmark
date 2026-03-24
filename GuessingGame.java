import java.util.Random;
import java.util.Scanner;

public class GuessingGame {

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    static String playerName;
    static int secretNumber;
    static int attempts;
    static final int MAX_ATTEMPTS = 10;

    // a.
    public static void displayWelcome() {
        System.out.println("=====================================");
        System.out.println("      WELCOME TO THE GUESSING GAME   ");
        System.out.println("=====================================");

        System.out.print("Enter your name: ");
        playerName = scanner.nextLine();
System.out.println("\n========================================");
        System.out.println(" WELCOME TO THE GUESSING GAME!");
        System.out.println("========================================");
        System.out.println("\nHello, " + playerName + "!");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You have 10 attempts to guess it.");
        System.out.println("I will give you a hint after each guess.");
        System.out.println("Let's begin!\n");
    }

    // b. 
    public static int generateSecretNumber(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    // c.
    public static int getUserGuess() {
        int guess;

        while (true) {
            System.out.print("Enter your guess (1-100): ");
            if (scanner.hasNextInt()) {
                guess = scanner.nextInt();

                if (guess >= 1 && guess <= 100) {
                    return guess;
                } else {
                    System.out.println("Invalid! Please enter a number between 1 and 100.");
                }
            } else {
                System.out.println("Invalid! Please enter a number.");
                scanner.next(); // clear invalid input
            }
        }
    }

    // d. 
    public static void giveHint(int guess) {
        if (guess < secretNumber) {
            System.out.println("Too low! Try a higher number.\n");
        } else if (guess > secretNumber) {
            System.out.println("Too high! Try a lower number.\n");
        }
    }

    // e. Play game
    public static boolean playGame() {
        secretNumber = generateSecretNumber(1, 100);
        attempts = 0;

        while (attempts < MAX_ATTEMPTS) {
            attempts++;
            System.out.println("--- Attempt #" + attempts + " ---");

            int guess = getUserGuess();

            if (guess == secretNumber) {
                System.out.println("\nCongratulations " + playerName + "!");
                System.out.println("You guessed the number " + secretNumber + " in " + attempts + " attempts!");
                return true;
            } else {
                giveHint(guess);
            }
        }

        System.out.println("\nGAME OVER!");
        System.out.println("You've used all 10 attempts.");
        System.out.println("The secret number was " + secretNumber + ".");
        System.out.println("Better luck next time, " + playerName + "!");

        return false;
    }

    // f.
    public static void displayStats(boolean won) {
        String rating;

        if (won) {
            if (attempts == 1) rating = "Perfect!";
            else if (attempts <= 3) rating = "Excellent!";
            else if (attempts <= 6) rating = "Good job!";
            else rating = "Nice try lng!";
        } else {
            rating = "Better luck next time!";
        }

        System.out.println("\n================ GAME STATISTICS ================");
        System.out.println("Player: " + playerName);
        System.out.println("Secret Number: " + secretNumber);
        System.out.println("Attempts Used: " + attempts);
        System.out.println("Rating: " + rating);
        System.out.println("================================================\n");
    }

    // g.
    public static boolean askPlayAgain() {
        System.out.print("Would you like to play again, " + playerName + "? (Y/N): ");
        char choice = scanner.next().toUpperCase().charAt(0);
        scanner.nextLine(); // clear buffer
        return choice == 'Y';
    }

    // Main method
    public static void main(String[] args) {
        displayWelcome();

        boolean playAgain;
        do {
            boolean won = playGame();
            displayStats(won);
            playAgain = askPlayAgain();
        } while (playAgain);

        System.out.println("Thanks for playing!");
    }
}