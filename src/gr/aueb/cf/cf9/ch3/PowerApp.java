package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * Calculates the power of a number a^n
 * a^n = a *a *a ..... *a
 * (n times)
 */


public class PowerApp {
    public static void main(String[] args) {

        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int base = 0;
        int power = 0;
        int result = 1;
        int i = 1;

        //Data input
        System.out.println("What is the base?");
        base = scanner.nextInt();
        System.out.println("What is the power?");
        power = scanner.nextInt();

        //Data processing / expressions
        while (i <= power) {
            result *= base;
            i++;
        }

        //Data Output
        System.out.printf("%d ^ %d = %d \n", base, power, result );


    }
}
