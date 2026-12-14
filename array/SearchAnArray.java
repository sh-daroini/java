package array;

import java.util.Scanner;

public class SearchAnArray {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int[] numbers = {1, 4, 3, 7, 4, 9, 5, 2, 5};
        boolean isFound = false;
        int target;
        System.out.print("Enter the number: ");
        target = scan.nextInt();

        for(int i = 0; i < numbers.length; i++) {
            if(target == numbers[i]) {
                System.out.printf("The number %d has found in the index of %d.", target, i);
                isFound = true;
                break;
            }
        }

        if(!isFound) {
            System.out.printf("The number %d doesn't exist", target);
        }

        scan.close();
    }
}
