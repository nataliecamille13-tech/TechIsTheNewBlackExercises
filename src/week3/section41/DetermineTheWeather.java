package week3.section41;

public class DetermineTheWeather {

    public static String determineWeather(int temperature) {

        switch (temperature) {
            case 20:
                return "Sunny";

            case 10:
                return "Cloudy";

            case 0:
                return "Snowy";

            case -20:
                return "Freezing";

            default:
                return "Not found";
        }
    }

    public static void main(String[] args) {

        System.out.println(determineWeather(20));
        System.out.println(determineWeather(10));
        System.out.println(determineWeather(0));
        System.out.println(determineWeather(-20));
    }
}
