package methods;

import java.util.Scanner;

public class BankProg {
    static Scanner scan = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        // Java Banking Program
        
        // Declare variables.
        boolean isRunning = true;
        double balance = 1000;
        int choice;

        while (isRunning) {
            // Display menu.
            System.out.println("");
            System.out.println("******************");
            System.out.println("Banking Program");
            System.out.println("******************");
            System.out.println("1. Show balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("******************");

            // Get and process the user's choice.
            System.out.print("Enter the number: ");
            choice = scan.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("Invalid choice.");
            }
        }

        // ShowBalance().

        // deposit()

        // withdrwa()

        // Accept messages.

        scan.close();
    }

    static void showBalance(double balance) {
        System.out.printf("Current balance: $%.2f%n", balance);
    }

    static double deposit() {
        System.out.print("What is the amount: ");
        double amount = scan.nextDouble();

        if (amount < 0) {
            System.out.println("Can't be negative!");
            return 0;
        } else {
            System.out.println("Deposit suksess");
            return amount;
        }
    }

    static double withdraw(double balance) {
        System.out.print("What is the amount: ");
        double amount = scan.nextDouble();

        if (amount < 0) {
            System.out.print("Amount can't ne negative.");
            return 0;
        } else if (amount > balance) {
            System.out.print("Insufficient funds.");
            return 0;
        } else {
            System.out.print("Withdraw successfull.");
            return amount;
        }
    }
}
