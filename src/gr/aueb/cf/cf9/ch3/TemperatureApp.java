package gr.aueb.cf.cf9.ch3;


import java.util.Scanner;

/**
 * The user supplies an integer that represents a temperature. The program calculates if the temperature is less than 0
 * then a variable becomes true otherwise it is false.
 */

public class TemperatureApp {
    public static void main(String[] args) {
        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int temperature = 0;
        boolean isTempBelowZero = false;

        //Data input
        System.out.println("What is the temperature?");
        temperature = scanner.nextInt();

        //Data processing / expressions
        isTempBelowZero = temperature < 0 ;

        //Data Output
        System.out.printf("The temperature is below zero: " + isTempBelowZero);
        System.out.printf("The temperature is below zer: %b \n", isTempBelowZero);
    }
}
