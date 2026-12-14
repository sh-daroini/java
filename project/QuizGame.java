package project;

import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        // Java Quiz Game

        // Question array[]
        String[] questions = {
                "What is 6 * 7? ",
                "Who is the first president of indonesia? ",
                "how many times does muslims pray in a day? ",
                "something that used to store some values? "
        };

        // option array[]
        String[][] options = {
                { "1. 45", "2. 42", "3. 37", "4. 60" },
                { "1. Ir. Soekarno", "2. dr. tirta", "3. Bung hatta", "4. Jokowi" },
                { "1. 4", "2. 7", "3. 5", "4. 6" },
                { "1. string", "2. numbers", "3. items", "4. variables" }
        };
        // declare variables
        int[] answers = {2, 1, 3, 4};
        int score = 0;
        int guess;

        Scanner scan = new Scanner(System.in);

        // welcome message
        System.out.println("******************************");
        System.out.println("Welcome to the java quiz game.");
        System.out.println("******************************");

        // question (loop)
        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);

            // options
            for(String option: options[i]) {
                System.out.println(option);
            } 
            
            // get guess from user
            System.out.print("Enter your guess: ");
            guess = scan.nextInt();

            if (guess == answers[i]) {
                System.out.println("********");
                System.out.println("Correct!");
                System.out.println("********");
                score++;
            } else {
                System.out.println("********");
                System.out.println(" Wrong ");
                System.out.println("********");
            }
        }

        System.out.println("Your final score is : " + score + " out of " + questions.length);
        // check our guess
        // display final score

        scan.close();
    }
}
