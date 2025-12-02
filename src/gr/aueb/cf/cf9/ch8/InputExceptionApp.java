package gr.aueb.cf.cf9.ch8;

import java.util.Scanner;

/**
 * InputException demo
 * it happens when the java.util.scanner fails to parse
 * the input according to the type requested
 */

public class InputExceptionApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;

        System.out.println("Please insert an integer");
//        num1 = scanner.nextInt(); // InputMismatchException if input is not an integer

        while (!scanner.hasNextInt()) {
            System.out.println("Error: Please insert a valid integer");
            scanner.nextLine(); // discard invalid input
        }
        num1 = scanner.nextInt();

        System.out.println("Num: " + num1);
    }
}
