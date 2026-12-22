package week3.section39;

public class Compare3Integers {

    // Static method to compare three integers
    public static char compareIntegers(int num1, int num2, int num3) {

        int sum = num1 + num2;

        if (sum > num3) {
            return 'P';
        } else if (num3 > sum) {
            return 'N';
        } else {
            return 'E';
        }
    }

    public static void main(String[] args) {
        System.out.println(compareIntegers(1, 2, 3));
        System.out.println(compareIntegers(10, 20, 15));
        System.out.println(compareIntegers(5, 7, 12));
        System.out.println(compareIntegers(3, 3, 6));
        System.out.println(compareIntegers(2, 2, 40));
    }
}
