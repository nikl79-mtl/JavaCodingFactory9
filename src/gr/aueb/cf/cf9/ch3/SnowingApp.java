package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * The user enters the temperature in celsius and if it is raining and the app calculates if it will snow;
 */


public class SnowingApp {
    public static void main(String[] args) {

        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int temperature = 0;
        boolean isRaining = false;
        boolean isTempBelowZero = false;
        boolean isSnowing = false;

        //Data input
        System.out.println("What is the temperature?");
        temperature = scanner.nextInt();
        System.out.println("Is it raining?");
        isRaining = scanner.nextBoolean();

        //Data processing / expressions
        isTempBelowZero = temperature < 0 ;
        isSnowing = isTempBelowZero && isRaining;

        //Data Output
        //System.out.printf("It is Raining: " + isRaining + "\n");
        //System.out.printf("The temperature is below zer: %b \n", isTempBelowZero);
        System.out.printf("It is Snowing: " + isSnowing);

    }
}
