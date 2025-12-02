package gr.aueb.cf.cf9.ch2;

/**
 * Adds two integers and prints the result
 * in the terminal.
 */

public class AddApp {
    public static void main(String[] args) {
        int num1 = 500_000;
        int num2 = 10_000;
        int result = 0;

        result = num1 + num2;

        System.out.println("Result: " + result);
        System.out.println("The sum of " + num1 + " and " + num2 + " is "+ result);

        System.out.printf("The sum of %d and %d is %d \n", num1, num2, result);
        System.out.printf("The sum of %,d and %,d is %,d \n", num1, num2, result);
    }
}
