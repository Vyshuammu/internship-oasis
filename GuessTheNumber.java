import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int totalScore = 0; // keep track of points
        int rounds = 0;

        System.out.println("=== Welcome to Guess the Number Game ===");
        System.out.println("Rules: You have to guess a number between 1 and 100.");
        System.out.println("You will get a maximum of 7 attempts per round.");
        System.out.println("Points: Fewer attempts = higher points!");
        System.out.println("-----------------------------------------");

        boolean playAgain = true;
        while (playAgain) {
            rounds++;
            int numberToGuess = rand.nextInt(100) + 1; // random 1–100
            int attempts = 0;
            int maxAttempts = 7;
            boolean guessedCorrectly = false;

            System.out.println("\nRound " + rounds + " begins!");
            
            while (attempts < maxAttempts) {
                attempts++;
                System.out.print("Attempt " + attempts + " - Enter your guess: ");
                int guess = sc.nextInt();

                if (guess == numberToGuess) {
                    System.out.println("🎉 Congratulations! You guessed the number in " + attempts + " attempts.");
                    guessedCorrectly = true;

                    // Score logic: more attempts → fewer points
                    int points = (maxAttempts - attempts + 1) * 10;
                    totalScore += points;
                    System.out.println("You earned " + points + " points this round.");
                    break;
                } else if (guess < numberToGuess) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("❌ Sorry, you ran out of attempts. The number was: " + numberToGuess);
            }

            System.out.println("Your total score after " + rounds + " rounds is: " + totalScore);

            System.out.print("Do you want to play another round? (yes/no): ");
            String response = sc.next().toLowerCase();
            if (!response.equals("yes") && !response.equals("y")) {
                playAgain = false;
            }
        }

        System.out.println("\n=== Game Over ===");
        System.out.println("You played " + rounds + " rounds with a total score of " + totalScore + " points.");
        System.out.println("Thanks for playing! 🎮");
        sc.close();
    }
}


