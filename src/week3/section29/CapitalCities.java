package week3.section29;

public class CapitalCities {

    // Static method that returns a list of capital cities
    public static String getCapitalCities() {
        String city1 = "Canberra";
        String city2 = "Kathmandu";
        String city3 = "Dakar";

        return city1 + ", " + city2 + ", " + city3;
    }

    public static void main(String[] args) {

        // Call the static method and print the result
        System.out.println(getCapitalCities());
    }
}
