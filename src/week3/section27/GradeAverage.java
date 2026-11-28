package week3.section27;

public class GradeAverage {

    // Instance method that calculates the average
    public double findAverage() {
        double num1 = 90.5;
        double num2 = 77.6;
        double num3 = 88.0;

        return (num1 + num2 + num3) / 3;
    }

    public static void main(String[] args) {

        // Create an instance of the Main class
        GradeAverage obj = new GradeAverage();

        // Call the method and print the average
        System.out.println(obj.findAverage());
    }
}
