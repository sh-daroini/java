import java.util.Scanner;

public class EnhanchedSwitches {
    public static void main(String[] args) {
        // Enhanced switch: A replacement to many `else if` statements (java14 feature)

        Scanner scan = new Scanner(System.in);
        
        String Day = "";
        System.out.print("What day is it: ");
        Day = scan.nextLine().toLowerCase();

        switch (Day) {
            case "monday", "tuesday", "wednesday", "thursday", "friday" ->  System.out.print("It is a weekday ");
            case "saturday", "sunday" -> System.out.print("It is a weekend ");
            
            default -> System.out.print(Day + " is not a day");
        }

        scan.close();
    }
}
