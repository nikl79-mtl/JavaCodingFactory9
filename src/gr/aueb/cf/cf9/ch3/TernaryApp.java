package gr.aueb.cf.cf9.ch3;


import java.util.Scanner;

/**
 * Calculates the smallest between two integers provided by the user
 */


public class TernaryApp {
    public static void main(String[] args) {

        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int min = 0;

        //Data input
        System.out.println("Please give me two numbers");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        //Data processing / expressions
        /**
        if (num1 > num2) {
            min = num2;
        } else {
            min = num1;
        }
        */

        min = num1 < num2 ? num1 : num2;

        //Data Output
        System.out.printf("between %d and %d the smallest number is %d! \n", num1, num2, min );

    }
}
