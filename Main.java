import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double height = 0;
        double width = 0;
        double area = 0;

        System.out.print("Enter height: ");
        height = scan.nextDouble();

        System.out.print("Enter width: ");
        width = scan.nextDouble();

        area = height * width;

        System.out.println("Area: " + area + "cm²");

        scan.close();
    }
}