package gr.aueb.cf.cf9.ch5;

/**
 * Demo of floating expressions
 */

public class FloatingExpressions {
    public static void main(String[] args) {
        int intNum = 10;
        float floatNum = 10.5f;
        double doubleNum = 10.56789;

        double result = 0.0;

        result = intNum + floatNum + doubleNum; //everything is converted to the largest data type

        System.out.println("Result is: " + result);
        System.out.printf("Result is: %.2f", result);
    }
}
