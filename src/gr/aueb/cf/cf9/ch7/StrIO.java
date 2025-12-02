package gr.aueb.cf.cf9.ch7;

import java.util.Scanner;

public class StrIO {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = "";
        String str2 = "";

        System.out.println("Please enter two strings"); // true
        str = scanner.nextLine();
        str2 = scanner.nextLine();
        System.out.println("You entered:"); // true

        System.out.println("Length "+ str.length()); // true
        System.out.printf("City: %s\n", str2); // true
    }
}
