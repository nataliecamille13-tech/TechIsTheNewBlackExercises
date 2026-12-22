package week3.section33;

import java.util.Scanner;

public class SayHelloToTheWorld {

    public static void sayHello(String name) {
        System.out.println("Hello, " + name + "!");
        System.out.println("Merhaba, " + name + "!");
        System.out.println("Hola, " + name + "!");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String name = input.nextLine();

        sayHello(name);
    }
}