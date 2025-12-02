package gr.aueb.cf.cf9.review.senior_level;
import java.util.Scanner;

/**
 * Finds the maximum value in an array of integers.
 */


public class ArrayMax {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int size = 5;
        int[] numbers = new int[size];
        int maxPosition = 0;
        int maxValue = 0;

        System.out.println("Please enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            while (!scanner.hasNextInt()) {
                System.out.println("Error: Please insert a valid integer");
                scanner.nextLine(); // discard invalid input
            }

            numbers[i] = scanner.nextInt();
        }

        maxPosition = getMaxPosition(numbers);
        maxValue = numbers[maxPosition];

        System.out.printf("The maximum value is %d at position %d \n", maxValue, (maxPosition + 1));
    }

/**
     * Returns the position of the maximum value in the given array.
     *
     * @param arr the array of integers
     * @return the position of the maximum value, or Integer.MIN_VALUE if the array is null or empty
     */

    public static int getMaxPosition(int[] arr) {
        if (arr == null || arr.length == 0) return Integer.MIN_VALUE;

        int maxValue = 0;
        int maxPosition = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxValue) {
                maxValue = arr[i];
                maxPosition = i;
            }
        }
        return maxPosition;
    }
}