import java.util.Scanner;

public class Shop {
    public static void main(String[] args) {
        System.out.println("Welcome to the shop!");
        Scanner scan = new Scanner(System.in);
        String item = "";
        double price = 0.0;
        int quantity = 0;
        char currency = ' ';
        double total = 0.0;

        System.out.print("Enter item name: ");
        item = scan.nextLine();
        System.out.print("Enter item price: ");
        price = scan.nextDouble();
        System.out.print("Enter item quantity: ");
        quantity = scan.nextInt();
        System.out.print("Enter currency symbol: ");
        currency = scan.next().charAt(0);

        total = price * quantity;
        System.out.println("Total cost for " + quantity + " " + item + "(s): " + currency + total);
        scan.close();
    }
}
