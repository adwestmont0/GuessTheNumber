// Murali, Adithya N

import java.util.Scanner;
public class GuessingGame
{
	public static void main(String args[])
	{
		// generate a random number from 1 to 50
		int guessNumber = (int)(Math.random() * 50) + 1;
		
		int NumberOfAttempts = 1;
		int yourGuessNumber;

		Scanner s = new Scanner(System.in);

		do {
		    System.out.println("Enter a number (Attempt #" + NumberOfAttempts++ + "): ");
		    yourGuessNumber = s.nextInt();
            // If the user has exceeded allowed attempts, reveal the number and end the game
            if (NumberOfAttempts > 7 && yourGuessNumber != guessNumber) {
                System.out.println("Too many attempts. The number was " + guessNumber + ".");
                break;
            }

            if (yourGuessNumber < guessNumber) {
                System.out.println("Too low! Try again.");
            } else if (yourGuessNumber > guessNumber) {
                System.out.println("Too high! Try again.");
            } else {
                // correct guess
                if (NumberOfAttempts <= 5) {
                    System.out.println("Congratulations! You're a pro. You guessed the number in " + NumberOfAttempts + " attempts.");
                } else {
                    System.out.println("Congratulations! You guessed the number in " + NumberOfAttempts + " attempts.");
                }
                break;
            }
        } while (guessNumber != yourGuessNumber);

        // Letter guessing game
        char guessLetter = (char) (Math.random() * 26 + 'a');
        char yourGuessLetter;
        int attempts = 1;

        do {
            System.out.println("Enter a letter (Attempt #" + attempts++ + "): ");
            yourGuessLetter = s.next().charAt(0);
            // If the user has exceeded allowed attempts, reveal the letter and end the game
            if (attempts > 7 && yourGuessLetter != guessLetter) {
                System.out.println("Too many attempts. The letter was " + guessLetter + ".");
                break;
            }

            if (yourGuessLetter < guessLetter) {
                System.out.println("Too low! Try again.");
            } else if (yourGuessLetter > guessLetter) {
                System.out.println("Too high! Try again.");
            } else {
                // correct guess
                if (attempts <= 5) {
                    System.out.println("Congratulations! You're a pro. You guessed the letter in " + attempts + " attempts.");
                } else {
                    System.out.println("Congratulations! You suck.");
                }
                break;
            }
        } while (guessLetter != yourGuessLetter);

        s.close();
	}
}