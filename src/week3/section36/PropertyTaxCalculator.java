package week3.section36;

public class PropertyTaxCalculator {

    public static double calculatePropertyTax(double assessedValue, double taxRate, double exemptions) {
        double taxableValue = assessedValue - exemptions;
        double annualPropertyTax = taxableValue * taxRate / 100;

        return annualPropertyTax;
    }

    public static void main(String[] args) {

        System.out.println(calculatePropertyTax(200000.0, 1.5, 5000.0));

        System.out.println(calculatePropertyTax(150000.0, 2.0, 2000.0));

        System.out.println(calculatePropertyTax(300000.0, 1.25, 10000.0));

    }
}
