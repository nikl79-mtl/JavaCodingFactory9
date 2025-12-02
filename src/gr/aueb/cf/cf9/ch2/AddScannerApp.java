package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

/**
 * Reads two integers from standard input and calculates their sum
 */


public class AddScannerApp {
    public static void main(String[] args) {
        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int result = 0;

        System.out.println("Please enter two integers:");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        result = num1 + num2;

        System.out.printf("The sum of %d and %d is %d \n", num1, num2, result);


    }
}
