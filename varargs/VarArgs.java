package varargs;

public class VarArgs {
    public static void main(String[] args) {
        // VarArgs (Variabel arguments) = Allowing a method to accept a varying number
        // of arguments
        // makes methods more flexible. No need for overloaded methods.
        // Overloaded methods are Methods that share the same name but have different
        // parameters.
        // Java will pack the arguments into an array.
        // ..(ellipsis)

        System.out.println(add(1, 3, 6, 23, 5, 5));
        System.out.println(average(2, 4, 6, 3, 1, 8, 0, 9, 9, 8, 6, 4));
    }

    static int add(int... numbers) {
        int result = 0;
        for (int number : numbers) {
            result += number;
        }
        return result;
    }

    static double average(double... numbers) {
        double sum = 0;

        if (numbers.length == 0) {
            return 0;
        }

        for (double number : numbers) {
            sum += number;
        }
        return sum / numbers.length;
    }
}
