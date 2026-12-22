package week3.section33;

public class WelcomeMessageMethod {

    public static void welcomeMessage(String company) {
        System.out.println("Welcome to " + company + ", your home to level up your entire game!");
    }

    public static void main(String[] args) {
        String company = "Google";
        welcomeMessage(company);
    }
}

