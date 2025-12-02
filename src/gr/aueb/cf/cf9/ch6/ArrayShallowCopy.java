package gr.aueb.cf.cf9.ch6;

/**
 * When we shallow
 */


public class ArrayShallowCopy {
    public static void main(String[] args) {
        int[] arr1 = { 1, 2, 3, 4 };
        int[] arr2 = arr1; //shallow copy

        arr2[0] = 1000;
        System.out.println(arr1[0]);
    }
}
