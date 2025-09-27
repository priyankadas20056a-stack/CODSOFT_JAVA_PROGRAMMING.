import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int totalScore = 0; // score across rounds
        boolean playAgain = true;

        System.out.println("================================= NUMBER GUESSING GAME =================================");

        while (playAgain) {
            int lowerBound = 1;
            int upperBound = 100;
            int numberToGuess = rand.nextInt(upperBound - lowerBound + 1) + lowerBound;
            int attempts=0;
            int maxAttempts = 5;  // limit attempts
            boolean guessedCorrectly = false;

            System.out.println("\nI have picked a number between " + lowerBound + " and " + upperBound + ".");
            System.out.println("You have " + maxAttempts + " attempts to guess it!");

            // loop for guessing
            while (attempts < maxAttempts) {
                System.out.print("\nEnter your guess: ");
                int userGuess = sc.nextInt();
                attempts++;

                if (userGuess == numberToGuess) {
                    System.out.println("🎉 Congratulations! You guessed the number in " + attempts + " attempts.");
                    totalScore += (maxAttempts - attempts+1 ); // higher score for fewer attempts
                    guessedCorrectly = true;
                    break;
                } else if (userGuess < numberToGuess) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("\n ❌❌ Out of attempts! The number was: " + numberToGuess);
            }

            System.out.println("\nYour current score: " + totalScore);

            // Ask to play again
            System.out.print("\nDo you want to play again? (yes/no): ");
            String choice = sc.next();
            if (!choice.equalsIgnoreCase("yes")) {
                playAgain = false;
            }
        }

        System.out.println("\n================================= GAME OVER =================================");
        System.out.println("Your final score: " + totalScore);
        System.out.println("Thanks for playing! 👋");
         System.out.println("\n=================================  =========================================");

        sc.close();
    }
}
