package week3.section27;

public class Savings {

    // Instance method that calculates 10% savings
    public double calculateSavings() {
        double salary = 130000.00;
        double savings = salary * 0.10;

        return savings;
    }

    public static void main(String[] args) {

        // Create an instance of the Main class
        Savings obj = new Savings();

        // Call the method and print the savings amount
        System.out.printf("%.2f%n", obj.calculateSavings());
    }
}
