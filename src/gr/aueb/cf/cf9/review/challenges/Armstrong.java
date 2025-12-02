package gr.aueb.cf.cf9.review.challenges;

import java.util.Scanner;

/**
 * Armstrong number checker challenge.
 * An Armstrong number (also known as a narcissistic number) is a number that is equal to the sum of its own digits
 * each raised to the power of the number of digits.
 * For example, 153 is an Armstrong number because 1^3 + 5^3 + 3^3 = 153.
 */

public class Armstrong {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number to check if it's an Armstrong number:");
        int number = scanner.nextInt();

        if (isArmstrong(number)) {
            System.out.println(number + " is an Armstrong number.");
        } else {
            System.out.println(number + " is NOT an Armstrong number.");
        }
    }

    public static int getPowerOf(int number, int power) {
        int result = 1;
        for (int i = 0; i < power; i++) {
            result *= number;
        }
        return result;
    }

    public static boolean isArmstrong(int number) {
        String numberStr = String.valueOf(number);
        int noOfDigits = numberStr.length();
        int sum = 0;


        for (int i = 0; i < numberStr.length(); i++) {
            char c = numberStr.charAt(i);
            int currentNum = Character.getNumericValue(c);
            sum += getPowerOf(currentNum, noOfDigits);
            }
        return sum == number;
        }

    }
