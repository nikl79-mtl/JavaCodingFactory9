package gr.aueb.cf.cf9.ch5;

import java.util.Scanner;

/**
 * Defines two methods isEven and isOdd to control an integer
 */

public class EvenOdd {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int num = 0;
    boolean isEven = false;
    boolean isOdd = false;

    System.out.println("Please enter a number: ");
    num = scanner.nextInt();

    isEven = isEven(num);
    isOdd = isOdd(num);

    System.out.printf("The number %d is even: %b \n", num, isEven);
    System.out.printf("The number %d is odd: %b \n", num, isOdd);

}

public static boolean isEven(int a) {
    return a % 2 == 0;
    }

public static boolean isOdd(int b) {
        return !isEven(b);
    }

}
