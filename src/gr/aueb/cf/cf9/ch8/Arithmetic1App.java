package gr.aueb.cf.cf9.ch8;

import static gr.aueb.cf.cf9.ch5.CalculatorApp.div;

/**
 * create an arithmetic exception without handling it
 */

public class Arithmetic1App {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        //int c = a / b; // ArithmeticException: / by zero
        int c = div(a, b);
        System.out.println(c);
    }
}
