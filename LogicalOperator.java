import java.util.Scanner;

public class LogicalOperator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // || = OR
        // && = AND
        // !  = NOT

        String username;
        boolean isValid = true;

        System.out.print("Enter your name (4-12 char): ");
        username = scan.nextLine();

        if(username.length() < 4 || username.length() > 12) {
            System.out.print("username char must 4-12 char");
            isValid = false;
        } else if (username.contains(" ") || username.contains("_")) {
            System.out.print("Username must not contain space or underscore");
            isValid = false;
        }

        if (isValid) {
            System.out.print("Hi " + username);
        }

        scan.close();
    }
}
