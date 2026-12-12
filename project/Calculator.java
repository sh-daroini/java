package project;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        double num1;
        double num2;
        char operator;
        double result = 0;
        boolean validOperator = true;

        System.out.print("Enter the first number: ");
        num1 = scan.nextDouble();

        System.out.print("Enter the operator (+, -, *, /, ^): ");
        operator = scan.next().charAt(0);

        System.out.print("Enter the second number: ");
        num2 = scan.nextDouble();

        switch (operator) {
            case '+' -> result = num1 + num2; 
            case '-' -> result = num1 - num2;
            case '*' -> result = num1 * num2;
            case '/' -> {
                if(num2 == 0) {
                    System.out.print("cannot devide by zero");
                    validOperator = false;
                } else {
                    result = num1 / num2;
                }
            }
            case '^' -> result = Math.pow(num1, num2);
            default -> {
                System.out.print("invalid");
                validOperator = false;
            }
        }

        if (validOperator) {
            System.out.print("The result is: " + result);
        }

        scan.close();
    }
}
