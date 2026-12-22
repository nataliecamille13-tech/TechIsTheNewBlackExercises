package week3.section38;

public class ConcatenateTwoStrings {
    // Static method to concatenate two strings
    public static String concatenateStrings(String str1, String str2) {
        return str1 + str2;
    }

    public static void main(String[] args) {
        System.out.println(concatenateStrings("Hello", "World"));
        System.out.println(concatenateStrings("Java", "Programming"));
        System.out.println(concatenateStrings("Goodbye", "Cruel World"));
    }
}
