package array;

import java.util.Arrays;

public class Array {
    public static void main(String[] args) {
        // Array: A variable that stores more than one value.
        String[] fruits = {"Apple", "Orange", "Mango", "Pineapple"};
        Arrays.sort(fruits);
        // Arrays.fill(fruits, "Pear");

        // for (int i = 0; i < fruits.length; i++) {
        //     System.out.print(fruits[i] + ", ");
        // }


        // enhanched for loop, also known as for each loop 👇

        for (String fruit : fruits) {
            System.out.println(fruit);
        }

    }
}
