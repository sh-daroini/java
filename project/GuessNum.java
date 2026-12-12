package project;

import java.util.Random;
import java.util.Scanner;

public class GuessNum {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Random rand = new Random();

        
        // variables
        int userInput = 0;
        int userChoice = 0;
        int compInput = 0;
        int userAttempt = 1;
        
        System.out.print("What is the range? ");
        userInput = scan.nextInt();
        compInput = rand.nextInt(userInput);

        // user input
        while(userChoice != compInput && userAttempt < 5) {
            System.out.print("Guess the number: ");
            userChoice = scan.nextInt();
            if(userChoice < compInput) {
                System.out.println("Too low, try again!");
                userAttempt++;
            }else if(userChoice > compInput) {
                System.out.println("Too high, try again!");
                userAttempt++;
            }
        }

        if(userAttempt < 5) {
            System.out.print("Congratulations!, the number is " + compInput + ", You did it in " + userAttempt + " attempt!");
        }

        System.out.println("Percobaan habis, anda gagal menebak comp guess");


        scan.close();
    }
}
