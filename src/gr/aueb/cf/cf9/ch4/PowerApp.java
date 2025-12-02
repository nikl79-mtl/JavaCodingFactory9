package gr.aueb.cf.cf9.ch4;

import java.util.Scanner;

/**
 * Calculate power of a given number
 */

public class PowerApp {
    public static void main(String[] args) {

        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int power = 0;
        int result = 1;


        //Data input
        System.out.println("Please enter a number:");
        num = scanner.nextInt();
        System.out.println("Please enter the power:");
        power = scanner.nextInt();


        //Data processing / expressions
        for (int i = 1; i <= power; i++){
            System.out.println(i);
            result *= num;
        }

        //Data Output
        System.out.println(result);
        //System.out.printf("The d% power of %d is %d!", power, num, result);


    }
}
