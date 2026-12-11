public class StringMethod {
    public static void main(String[] args) {
        String str = "Hello, World!";
        System.out.println("Original String: " + str);

        int index = str.indexOf("World");
        System.out.println("Index of 'World': " + index);

        char charAtIndex = str.charAt(7);
        System.out.println("Character at index 7: " + charAtIndex);

        int lastIndex = str.lastIndexOf("o");
        System.out.println("Last index of 'o': " + lastIndex);

        // isEmpty
        boolean isEmpty = str.isEmpty();
        if (isEmpty) {
            System.out.println("The string is empty.");
        } else {
            System.out.println("The string is not empty.");
        }

        // contains
        boolean containsHello = str.contains("Hello");
        if (containsHello) {
            System.out.println("The string contains 'Hello'.");
        } else {
            System.out.println("The string does not contain 'Hello'.");
        }

        // equals
        String anotherStr = "Hello, World!";
        if (str.equals(anotherStr)) {
            System.out.println("The strings are equal.");
        } else {
            System.out.println("The strings are not equal.");
        }

        // replace character
        String replacedCharStr = str.replace('o', 'a');
        System.out.println("String after replacing 'o' with 'a': " + replacedCharStr);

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

        // substring
        String email = "yahya@example.com";
        String domain = email.substring(email.indexOf("@") + 1);
        System.out.println("Domain: " + domain);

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
