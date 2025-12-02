package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

/**
 * the users provide their weight in kilos and the programm returns the weight in grams.
 * We assume that one kilo is 1000 grams.
 */


public class KiloToGrams {

    public static void main(String[] args) {
        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int weightInKilos = 0;
        int weightInGrams = 0;
        final int GRAMS_IN_KILO = 1000;

        System.out.println("What is your weight in kilos?");
        weightInKilos = scanner.nextInt();

        weightInGrams = weightInKilos * GRAMS_IN_KILO;

        System.out.printf("If your weight in kilos is %d then your weight in grams is %d \n", weightInKilos, weightInGrams);

    }
}