import java.util.Random;
import java.util.Scanner;

public class Randoms {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Random rand = new Random();
        int x;
        int userInput = 0;
        int userGuess = 0;
        System.out.print("Enter a range of number: ");
        x = scan.nextInt();
        int randomNum = rand.nextInt(1, x); // Generates a random number between 1 (inclusive) and x (exclusive)

        while (randomNum != userInput) {
            System.out.print("Enter your guess: ");
            if (scan.hasNextInt()) {
                userInput = scan.nextInt();
                if (userInput < randomNum) {
                    System.out.println("Your guess is too low. Try again.");
                    userGuess++;
                } else if (userInput > randomNum) {
                    System.out.println("Your guess is too high. Try again.");
                    userGuess++;
                }
            } else {
                System.out.println("Please enter a valid integer.");
                scan.next(); // Clear the invalid input
            }
        }
        System.out.println("Congratulations! You guessed the correct number: " + randomNum);
        System.out.println("in " + userGuess + " attempts.");
        scan.close();
    }
}
