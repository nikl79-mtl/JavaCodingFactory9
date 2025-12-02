package gr.aueb.cf.cf9.ch6;

/**
 * How we pass an array as a formal parameter
 * and how we return an array from a method
 */


public class ArraysAndMethods {
    public static void main(String[] args) {
        int[] arr = { 10, 9, 8, 7, 6 };
        printArray(arr);
        printArray(arr, 2, 4);

    }

    /**
     * prints the contents of the array
     * @param arr the input array
     */

    public static void printArray(int[] arr) {
        for (int item: arr) {
            System.out.println(item + " ");
        }

    }
    public static void printArray(int[] arr, int low, int high) {
        if (low < 0 || high > arr.length) {
            return;
        }

        if ( low > high ) {
            return;
        }

        for (int i = low; i < high; i++) {
            System.out.println(arr[i]);
        }
    }
    public static int[] getArray5(int[] arr) {
        return new int[5];
    }
}
