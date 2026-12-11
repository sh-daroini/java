import java.util.Scanner;

public class Maths {
    public static void main(String[] args) {
        double num1 = 0;
        double num2 = 0;
        double sum = 0;
        double difference = 0;
        double product = 0;
        double quotient = 0;

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter first number: ");
        num1 = scan.nextDouble();

        System.out.print("Enter second number: ");
        num2 = scan.nextDouble();

        sum = num1 + num2;
        difference = num1 - num2;
        product = num1 * num2;
        quotient = num1 / num2;

        System.out.printf("Sum: %.2f%n", sum);
        System.out.printf("Difference: %.2f%n", difference);
        System.out.printf("Product: %.2f%n", product);
        System.out.printf("Quotient: %.2f%n", quotient);

        // Hypotenuse calculation
        double hypotenuse = Math.sqrt(Math.pow(num1, 2) + Math.pow(num2, 2));
        // double hypotenuse = Math.hypot(num1, num2);
        System.out.printf("Hypotenuse: %.2f%n", hypotenuse);


        //circumference calculation
        double circumference = 2 * Math.PI * num1;
        System.out.printf("Circumference: %.2f%n", circumference);

        //area calculation
        double area = Math.PI * Math.pow(num1, 2);
        System.out.printf("Area: %.2f%n", area);

        //volume calculation
        double volume = 4.0/3.0 * Math.PI * Math.pow(num1, 3);
        System.out.printf("Volume: %.2f%n", volume);

        scan.close();
    }   
}
