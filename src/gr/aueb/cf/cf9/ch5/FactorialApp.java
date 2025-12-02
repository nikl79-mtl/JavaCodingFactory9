package gr.aueb.cf.cf9.ch5;

import java.util.Scanner;

/**
 * Calculates factorial of a number n n!
 * 0! is 1
 * 1 * 2 * 3 * 4 *....* n
 */


public class FactorialApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int factorial = 0;

        System.out.println("Please enter a number: ");
        num = scanner.nextInt();

        factorial = facto(num); //inject the num real parameter.

        System.out.printf("The factorial of %d is %d", num, factorial);
    }

    /**
     * Calculates the factorial of n
     * @param n the number to calculate the factorial of.
     * @return the factorial of n.
     */

    public static int facto(int n) {
        int factorial = 1;
        for (int i = 1; i <= n; i++){
            factorial *= i; // factorial = factorial * i
        }
        return factorial;
    }
}
