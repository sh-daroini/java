package array;

import java.util.Scanner;

public class UserInputIntoArray {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String[] foods;
        int size;

        System.out.print("What number of food do u want: ");
        size = scan.nextInt();
        scan.nextLine();

        foods = new String[size];

        for(int i = 0; i < foods.length; i++) {
            System.out.print("Enter your food: ");
            foods[i] = scan.nextLine();
        }

        System.out.println("Your order are: ");

        for (String food : foods) {
            System.out.println(food);
        }

        scan.close();
    }
}
