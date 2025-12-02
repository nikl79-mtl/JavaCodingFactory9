package gr.aueb.cf.cf9.ch2;


import java.util.Scanner;

/**
 * gets an integer of amount in euro and converts to USD based on certain currency
 */

public class EuroToUsdConverter {
    public static void main(String[] args) {
        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int inputEuros = 0;
        int eurosToCents = 0;
        int centsToDollars = 0;
        int remainingCents = 0;
        final int PARITY = 99;
        final int CENTS_IN_DOLLAR = 100;

        //Data input
        System.out.println("How many euros would you like to convert?");
        inputEuros = scanner.nextInt();

        //Data processing / expressions
        eurosToCents = inputEuros * PARITY;
        centsToDollars = eurosToCents / CENTS_IN_DOLLAR;
        remainingCents = eurosToCents % CENTS_IN_DOLLAR;

        //Data Output
        System.out.printf("%d euros are equivalent to %d dollars and %d cents \n", inputEuros, centsToDollars, remainingCents);
    }
}
