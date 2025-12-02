package gr.aueb.cf.cf9.ch7;

import java.util.Scanner;

/**
 * String Type Casting to int
 */

public class StrTypeCast {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String lexeme = "";
        int num = 0;


        System.out.print("Please insert an integer: ");
        lexeme = scanner.nextLine();
        num = Integer.parseInt(lexeme);

        System.out.println("The number is: " + num);
    }
}
