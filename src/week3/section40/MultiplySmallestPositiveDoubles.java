package week3.section40;

public class MultiplySmallestPositiveDoubles {

    // Instance method to calculate fundraising percentage
    public double calculateFundraisingPercentage(double amountRaised, double goalAmount) {
        return (amountRaised / goalAmount) * 100;
    }

    public static void main(String[] args) {

        MultiplySmallestPositiveDoubles obj = new MultiplySmallestPositiveDoubles();

        System.out.println(obj.calculateFundraisingPercentage(2500.0, 10000.0));
        System.out.println(obj.calculateFundraisingPercentage(5000.0, 5000.0));
        System.out.println(obj.calculateFundraisingPercentage(10000.0, 5000.0));
    }
}
