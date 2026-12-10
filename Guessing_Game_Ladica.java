import java.util.Scanner; 

public class Guessing_Game_Ladica {

   
    public static void giveHint(int guess, int secret) {
        if (guess < secret) {
            System.out.println("Too low!");
        } else if (guess > secret) {
            System.out.println("Too high!");
        } else {
            System.out.println("Correct!");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int secret = (int) (Math.random() * 20) + 1;

        int[] guesses = new int[5];
        int tries = 0;

        System.out.println("=== GUESS THE NUMBER ===");
        System.out.println("I'm thinking of a number from 1 to 20.");
        System.out.println("You have 5 tries. Enter 0 to quit.");

        while (tries < 5) {
            System.out.print("Guess #" + (tries + 1) + ": ");
            int guess = input.nextInt();

            if (guess == 0) {
                System.out.println("Goodbye!");
                System.exit(0);
            }

            guesses[tries] = guess;
            tries++;
            giveHint(guess, secret);

            if (guess == secret) {
                System.out.println("You won in " + tries + " tries!");
                break;
            }
        }

        if (tries == 5 && guesses[4] != secret) {
            System.out.println("Out of tries! The number was " + secret + ".");
        }

        System.out.print("Your guesses: ");
        for (int i = 0; i < tries; i++) {
            System.out.print(guesses[i] + " ");
        }
        System.out.println();

        System.exit(0);
    }
}
