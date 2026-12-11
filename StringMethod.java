public class StringMethod {
    public static void main(String[] args) {
        String str = "Hello, World!";
        System.out.println("Original String: " + str);

        // Length of the string
        int length = str.length();
        System.out.println("Length: " + length);

        // Convert to uppercase
        String upperStr = str.toUpperCase();
        System.out.println("Uppercase: " + upperStr);

        // Convert to lowercase
        String lowerStr = str.toLowerCase();
        System.out.println("Lowercase: " + lowerStr);

        // Check if string contains a substring
        boolean containsWorld = str.contains("World");
        System.out.println("Contains 'World': " + containsWorld);

        // Replace a substring
        String replacedStr = str.replace("World", "Java");
        System.out.println("Replaced String: " + replacedStr);

        // Split the string
        String[] splitStr = str.split(", ");
        System.out.println("Split String: ");
        for (String s : splitStr) {
            System.out.println(s);
        }

        // Trim whitespace
        String strWithWhitespace = "   Hello, World!   ";
        String trimmedStr = strWithWhitespace.trim();
        System.out.println("Trimmed String: '" + trimmedStr + "'");
    }
}
