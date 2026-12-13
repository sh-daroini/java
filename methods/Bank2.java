package methods;

import java.util.Scanner;

public class Bank2 {
    static Scanner scan = new Scanner(System.in); 
    static double balance = 1000;

    public static void main(String[] args) {
        boolean isRunning = true;
        int choice;

        while (isRunning) {
            // Display menu inside the loop so it repeats
            System.out.println("******************");
            System.out.println("Banking Program");
            System.out.println("******************");
            System.out.println("1. Show balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("******************");

            // Get and process the user's choice
            System.out.print("Enter the number: ");
            choice = scan.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> isRunning = false;
                default -> System.out.println("Invalid choice.");
            }
        }

        System.out.println("Thank you! Have a nice day.");
        scan.close(); // Moved inside main, right before it ends
    }
    
    static void showBalance(double balance) {
        System.out.printf("Current balance: $%.2f%n", balance);
    }
    
    static void deposit() {
        System.out.print("What is the amount: ");
        double amount = scan.nextDouble();
        
        if (amount < 0) {
            System.out.println("Amount can't be negative.");
        } else {
            balance += amount;
            System.out.println("Deposit successful!");
        }
    }

    static double withdraw() {
        System.out.print("What is the amount: ");
        double amount = scan.nextDouble();

        if (amount < 0) {
            System.out.print("Amount can't ne negative.");
            return 0;
        } else if (amount > 0) {
            System.out.print("Insufficient funds.");
            return 0;
        } else {
            System.out.print("Withdraw successfull.");
            return amount;
        }
    }
}
