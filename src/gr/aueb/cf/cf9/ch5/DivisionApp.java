package gr.aueb.cf.cf9.ch5;

import java.util.Scanner;

/**
 * Division and remaining of decimals
 */

public class DivisionApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double num1 =  0.0; // we can also cast upon declaration: double num1 = (double) 0.0;
        double num2 =  0.0;
        double result = 0.0;
        double remaining = 0.0;

        System.out.println("Please enter 2 numbers:");
        num1 = scanner.nextDouble();
        num2 = scanner.nextDouble();

        result = num1/num2;
        remaining = num1 % num2;

        System.out.println("Result is: " + result);
        System.out.println("Remaining is: " + remaining);

    }
}
