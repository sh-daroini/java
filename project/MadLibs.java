package project;
import java.util.Scanner;

public class MadLibs {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String name = "";
        String adjective = "";
        String noun = "";
        String verb = "";
        
        System.out.print("Enter a name: ");
        name = scan.nextLine();
        System.out.print("Enter an adjective: ");
        adjective = scan.nextLine();
        System.out.print("Enter a noun: ");
        noun = scan.nextLine();
        System.out.print("Enter a verb: ");
        verb = scan.nextLine();

        String story = "Once upon a time, there was a " + adjective + " girl named " + name + ". She loved to " + verb + " in her " + noun + ".";

        scan.close();
        System.out.println(story);
    }
}
