import java.util.Scanner;

public class Statements {
    public static void main(String[] args) {
        // Example of a simple if statement
        Scanner scan = new Scanner(System.in);
        int x = 0;
        System.out.print("Enter a number: ");
        x = scan.nextInt();
        if (x > 5) {
            System.out.println("x is greater than 5");
        } else {
            System.out.println("x is not greater than 5");
        }

        // Example of a for loop
        for (int i = 0; i < x; i++) {
            System.out.println("Iteration: " + i);
        }

        // Example of a while loop
        int y = 0;
        while (y < x) {
            System.out.println("While loop iteration: " + y);
            y++;
        }

        scan.close();
    }
}
