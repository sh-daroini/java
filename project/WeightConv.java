package project;

import java.util.Scanner;

public class WeightConv {
    public static void main(String[] args) {
            // declare variables
    Scanner scan = new Scanner(System.in);
    double weight = 0;
    double convertedWeight = 0;
    int choice = 0;

    System.out.println("Welcome to the Weight Converter!");
    System.out.println("Please select the conversion option:");
    System.out.println("1. Convert pounds to kilograms");
    System.out.println("2. Convert kilograms to pounds");

    // prompt user for input
    System.out.print("Enter your choice (1 or 2): ");
    choice = scan.nextInt();
    System.out.print("Enter weight: ");
    weight = scan.nextDouble();

    // options 1 convert lbs to kg
    if (choice == 1) {
        convertedWeight = weight * 0.45359237;
        System.out.printf("Weight in kilograms: %.2f", convertedWeight);
    }
    // options 2 convert kg to lbs
    else if (choice == 2) {
        convertedWeight = weight * 2.20462;
        System.out.printf("Weight in pounds: %.2f", convertedWeight);
    }
    else {
        System.out.println("Invalid choice. Please select 1 or 2.");
    }
    // else not valid input

    scan.close();
    }
}
