package array2;

public class Array2D {
    public static void main(String[] args) {
        // 2D Array = An array where each element is an array, useful for storing a
        // matrix of data

        String[] fruits = { "apple", "pear", "banana" };
        String[] vegetables = { "potato", "onion", "garlic" };
        String[] meats = { "chicken", "beef", "fish" };

        String[][] groceries = { fruits, vegetables, meats };

        groceries[0][2] = "Starfruit";

        for (String[] foods : groceries) {
            for (String food : foods) {
                System.out.print(food + " ");
            }
            System.out.println();
        }

        telephone();
    }

    static void telephone() {
        char[][] phoneNum = {{'1', '2', '3'},
                             {'4', '5', '6'},
                             {'7', '8', '9'},
                             {'*', '0', '#'}};

        for (char[] nums : phoneNum) {
            for(char num : nums) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
}
