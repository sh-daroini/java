public class Printf {
    public static void main(String[] args) {

        // printf() method is used to format the output in a specific way
        // It allows you to control the number of decimal places, alignment, and other formatting options
        // The format specifiers used in printf() are similar to those used in C programming language
        // %s - String
        // %d - Integer
        // %f - Floating point number
        // %c - Character
        // %b - Boolean
        // %n - New line
        // %.2f - Floating point number with 2 decimal places
        // %10s - String with minimum width of 10 characters
        // %-10s - String with minimum width of 10 characters, left aligned
        // %10d - Integer with minimum width of 10 characters

        // %[flags][width][.precision]conversion-character

        // + outputs a plus sign for positive numbers and a minus sign for negative numbers
        // , outputs a comma as grouping separator for thousands
        // ( = outputs parentheses around negative numbers
        // space = outputs a space before positive numbers and a minus sign for negative numbers

        String name = "Syaihan";
        int age = 24;
        double height = 5.7;
        char initial = 'S';
        boolean isStudent = true;

        System.out.printf("Name: %s, \nAge: %d, \nHeight: %.1f feet, \nInitial: %c, \nIs Student: %b%n", name, age, height, initial, isStudent);

        // with width and precision
        int id1 = 123;
        int id2 = 4567;
        int id3 = 89;
        System.out.printf("%04d\n", id1);
        System.out.printf("%04d\n", id2);
        System.out.printf("%04d\n", id3);
    }
}
