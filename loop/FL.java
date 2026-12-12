package loop;
import java.util.Scanner;

public class FL {
    public static void main(String[] args) throws InterruptedException {
        Scanner scan = new Scanner(System.in);

        System.out.print("Number to count down: ");
        int start = scan.nextInt();

        for (int i = start; i > 0; i--) {
            System.out.println(i);
            Thread.sleep(1000);
        }

        System.out.print("Happy New Year!!!");

        scan.close();
    }
}
