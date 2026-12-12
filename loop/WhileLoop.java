package loop;
import java.util.Scanner;

public class WhileLoop {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String name = "";

        while(name.isEmpty()) {
            System.out.print("This is a robery, gimme your name!: ");
            name = scan.nextLine();
        }

        System.out.print("Hello " + name + ", You have a great day alright!");

        String response = "";

        while(!response.equals("q")) {
            System.out.print("You are playing a game");
            System.out.print("Press Q to quit: ");
            response = scan.nextLine().toLowerCase();
        }

        scan.close();
    }
}
