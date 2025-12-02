package gr.aueb.cf.cf9.ch8;

/**
 * handle exceptions properly
 */

public class Arithmetic2App {
    public static void main(String[] args) {
        int numerator =10;
        int denominator = 0;
        int result = 0;

        try {
            result = numerator / denominator;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.err.println("Error: Division by zero is not allowed.");
            e.printStackTrace();
            System.err.println(e.getMessage());
        } finally {
            System.out.println("Execution completed.");
        }
        System.out.println("Result outside try-catch: " + result);
        //Note that this is not a good practice we should have used input number validation instead
    }
}
