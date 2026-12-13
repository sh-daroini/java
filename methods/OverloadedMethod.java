package methods;

public class OverloadedMethod {
    public static void main(String[] args) {
        // Overloaded methods = Methods that share the same name, but different parameters
        //                      signature = Name + parameters
        
        add(4, 3);
        add(4, 3, 5);
    }

    static double add(double a, double b) {
        return a + b;
    }

    static double add(double a, double b, double c) {
        return a + b + c;
    }


}
