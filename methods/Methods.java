package methods;

public class Methods {
    public static void main(String[] args) {
        // method = A block of reusable code that is executed when called ()
        String person = "Syaihan";
        int age = 24;
        happyBirthday(person, age);

        System.out.println(square(3));
        
        double cubeResult = cube(3);
        System.out.println(cubeResult);

        String first = "Syaihan";
        String last = "Daroini";
        String fullNameResult = getFullName(first, last);
        System.out.println(fullNameResult);

        if(ageCheck(age)) {
            System.out.println("You may sign up");
        } else {
            System.out.println("You must be 18+ to sign up");
        }
    }

    static void happyBirthday(String name, int age) {
        System.out.println("Happy birthday to you!");
        System.out.printf("Happy birthday dear %s!\n", name);
        System.out.printf("You are %d years old.\n", age);
        System.out.println("Happy birthday to you!");
        System.out.println();

    }

    static double square(double num) {
        return num * num;
    }
 
    static double cube(double num) {
        return num * num * num;
    }

    static String getFullName(String firstName, String lastName) {
        return firstName + " " + lastName;
    }

    static boolean ageCheck(int age) {
        return age >= 18;
    }
}
