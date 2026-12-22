package week3.section37;

public class IsPositiveNumber {

    // Static method to check if a number is positive
    public static boolean isPositive(int number) {
        return number > 0;
    }

    public static void main(String[] args) {
        System.out.println(isPositive(5));   // true
        System.out.println(isPositive(-5));  // false
        System.out.println(isPositive(0));   // false
    }
}
