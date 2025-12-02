package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * Calculates the amount of digits in a number
 * Hint: when you divite java returns what is on the left of the comma
 * if you devide by ten you move the , to the left
 */


public class DigitsApp {
    public static void main(String[] args) {
        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int inputNum = 0;
        int num = 0;
        int digits = 0;


        //Data input
        System.out.println("Please enter a number:");
        inputNum = scanner.nextInt();

        num = inputNum;
        //Data processing / expressions
        while (num > 0) {
            num = num / 10;
            digits++;
        }

        //Data Output
        System.out.printf("the number %d has %d! digits \n", inputNum, digits );


    }
}
