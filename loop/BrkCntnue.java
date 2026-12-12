package loop;

public class BrkCntnue {
    public static void main(String[] args) {
        // break = Break out of the loop (STOP).
        // continue = Skip the current iteration of a loop (SKIP).
        
        for(int i = 1; i <= 15; i++) {
            if (i == 5) {
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println("");
        for(int i = 1; i <= 15; i++) {
            if (i == 5) {
                continue;
            }
            System.out.print(i + " ");
        }
    }
}
