public class StringOperationsDemo {
    public static void main(String[] args) {

        String str1 = "Hello";
        String str2 = "Java Programming";

        // 1. Find length of string
        System.out.println("Length of str1: " + str1.length());

        // 2. Find substring
        System.out.println("Substring: " + str2.substring(0, 4));

        // 3. Concatenate two strings
        String result = str1.concat(" ").concat(str2);
        System.out.println("Concatenated String: " + result);

    }
}
