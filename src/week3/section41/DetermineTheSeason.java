package week3.section41;

public class DetermineTheSeason {

    public static String determineSeason(int month) {

        switch (month) {
            case 12:
            case 1:
            case 2:
                return "Winter";

            case 3:
            case 4:
            case 5:
                return "Spring";

            case 6:
            case 7:
            case 8:
                return "Summer";

            case 9:
            case 10:
            case 11:
                return "Fall";

            default:
                return "Invalid month";
        }
    }

    public static void main(String[] args) {
        System.out.println(determineSeason(1));
        System.out.println(determineSeason(2));
        System.out.println(determineSeason(3));
        System.out.println(determineSeason(9));
        System.out.println(determineSeason(13));
    }
}
