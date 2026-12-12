package loop;

import java.util.Scanner;

public class NestedLoop {
    public static void main(String[] args) {
        // nested loop = A loop inside another loop, used often with matrices or DS&A (Data structure and algorithm)

        Scanner scan = new Scanner(System.in);

        int rows;
        int columns;
        char symbol;

        System.out.print("Enter the number of rows: ");
        rows = scan.nextInt();

        System.out.print("Enter the number of columns: ");
        columns = scan.nextInt();

        System.out.print("Enter the char: ");
        symbol = scan.next().charAt(0);

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= columns; j++) {
                System.out.print(symbol + " ");
            }
            System.out.println();
        }

        scan.close();
    }
}
