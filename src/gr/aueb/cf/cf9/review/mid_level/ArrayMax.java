package gr.aueb.cf.cf9.review.mid_level;

/**
 * Finds the maximum value in an array of integers.
 */


public class ArrayMax {
    public static void main(String[] args) {
        int[] arr = {3, 5, 7, 2, 8, -1, 4};
        int max = getMax(arr);
        System.out.println("Max value: " + max);
    }

    public static int getMax(int[] arr)  {
        if (arr == null || arr.length == 0) return Integer.MIN_VALUE;

        int max = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
}
