package gr.aueb.cf.cf9.review.challenges;

/**
 * We have an array with n elements from 1 to n+1 with one element missing.
 * Find the missing element.
 */


public class MissingElement {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6};
        int n = arr.length;
        int missingElement = findMissingElement(arr, n);
        System.out.println("The missing element is: " + missingElement);
    }

    public static int findMissingElement(int[] arr, int n) {
        int expectedSum = (n + 1) * (n + 2) / 2; // Sum of first n+1 natural numbers

        int actualSum = 0;

        for (int num : arr) {
            actualSum += num;
        }

        return expectedSum - actualSum; // The difference is the missing element
    }
}
