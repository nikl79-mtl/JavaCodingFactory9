package gr.aueb.cf.cf9.ch5;

import java.util.Scanner;

/**
 * calculates power
 */

public class PowerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int base = 0;
        int n = 0;
        int power = 0;

        System.out.println("Please enter a base and its power: ");
        base = scanner.nextInt();
        n = scanner.nextInt();

        power = calculatePower(base, n); //inject the num real parameter.

        System.out.printf("The power of %d ^ %d is %d", base, n, power);
    }

    public static int calculatePower(int base, int power) {
        int result = 1;

        for (int i = 1; i <= power; i++){
            System.out.println(i);
            result *= base;
        }

        return result;
    }
}

