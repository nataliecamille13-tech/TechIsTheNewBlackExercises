package week3.section26;

public class Factorial {

    public int getFactorial() {
        int factorial = 1;

        for (int i = 1; i <= 5; i++) {
            factorial *= i;
        }

        return factorial;
    }

    public static void main(String[] args) {
        Factorial obj = new Factorial();

        System.out.println(obj.getFactorial());
    }
}
