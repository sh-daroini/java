package project;

import java.util.Scanner;

public class Compound {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double principal = 0;
        double rate = 0;
        double time = 0;
        double year = 0;

        System.out.print("Enter principal amount: ");
        principal = scan.nextDouble();

        System.out.print("Enter annual interest rate (in %): ");
        rate = scan.nextDouble();

        System.out.print("Enter compounding frequency per year: ");
        time = scan.nextDouble();

        System.out.print("Enter number of years: ");
        year = scan.nextDouble();

        double amount = principal * Math.pow((1 + rate / (100 * time)), time * year);
        // double amount = principal * Math.pow((1 + rate / 100), time);
        System.out.printf("Total amount after " + year + " year/s: %.2f", amount);
        scan.close();
    }
}
