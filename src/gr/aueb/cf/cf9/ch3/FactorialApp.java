package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * Calculates factorial of a number
 * n! = 1 * 2 * .....  * n
 * eg 5! = 1 * 2 * 3 * 4 * 5 =
 */



public class FactorialApp {
    public static void main(String[] args) {

        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int number = 0;
        int result = 1;
        int i = 1;

        //Data input
        System.out.println("What is the number, the factorial of which you want to calculate?");
        number = scanner.nextInt();

        //Data processing / expressions
        while (i <= number) {
            result *= i;
            i++;
        }

        //Data Output
        System.out.printf("%d! = %d \n", number, result );

    }
}
