package gr.aueb.cf.cf9.ch6;

/**
 * Checks if an array is symmetric
 * a symmetric array is red the same from the beggining and the end
 * eg [1,2,3,3,2,1]
 */

public class ArraySymmetricNikos {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 5, 3, 2, 5 };
        boolean isSymmetric = checkSymmetry(arr);
        if (isSymmetric) {
            System.out.println("It IS symmetric");
        }
        else {
            System.out.println("It IS NOT symmetric");
        }

    }

    public static boolean checkSymmetry(int[] arr) {
        int[] invertedArr = invertArray(arr);
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != invertedArr[i]) {
                return false;
            }
        }
        return true;
    }

    public static int[] invertArray(int[] arr) {
        int[] resultArray = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            int j = i + 1;
            resultArray[i] = arr[arr.length-j];
        }
        return resultArray;
    }

}
