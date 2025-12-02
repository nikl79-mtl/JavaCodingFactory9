package gr.aueb.cf.cf9.ch6;

/**
 * Looks for an the index of an element in an array
 */

public class ArraySearch {
    public static void main(String[] args) {
        int[] arr  = {1,2,3,4,5,6,7,8,9,10};
        int value = 5;
        int position = 0;

        position = getPosition(arr, value);

        if (position == -1) {
            System.out.println("Value " + value + " has NOT been found!");
        }
        else {
            System.out.println("Value " + value + " has been found in position " + position + " !");
        }


    }

    /**
     * Returns the index of the fisrt element of the table that is equal to the value if it exists.
     * If it does not exist it returns -1
     * @param arr
     * @param value
     * @return
     */
    public static int getPosition(int[] arr, int value) {
        if (arr == null) return -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                return i;
                }
        }
        return -1;
    }
}
