package gr.aueb.cf.cf9.ch3;


import java.util.Scanner;

/**
 * Initial value, final value and increment size and calculates the amount of iterations
 */


public class GenericWhileApp {
    public static void main(String[] args) {
        //Declare and initialise vars
        int i = 1;
        int endVal = 10;
        int min = 0;

        while (i <= endVal) {
            System.out.println("i = " + i);
            i++;
        }

        //Data Output
        System.out.printf("Iterations: %d! \n", i-1 );

    }
}
