import java.util.Scanner;

public class Ternary {
    public static void main(String[] args) {
        int number = 10;
        String result = (number % 2 == 0) ? "Even" : "Odd";
        System.out.println("The number is: " + result);

        Scanner scan = new Scanner(System.in);
        int score;

        System.out.print("Enter your score: ");
        score = scan.nextInt();

        String hasil = (score > 65) ? "Pass" : "Fail";
        System.out.print("You " + hasil);
        
        scan.close();
    }
}
