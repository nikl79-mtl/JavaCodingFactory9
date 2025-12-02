package gr.aueb.cf.cf9.ch6;

public class ArrayMin {
    public static void main(String[] args) {
        int[] arr  = {2,2,3,4,5,1,7,8,9,10};
        int position = 0;
        position = getMinIndex(arr);

        System.out.println("The minimum value has been found in position " + position + " !");
    }

    public static int getMinIndex(int[] arr) {
        if ( arr == null || arr.length == 0) return -1;
        int minPosition = 0;
        int minValue = arr[minPosition];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < minValue) {
                minPosition = i;
                minValue = arr[i];
            }
        }

        return minPosition;

    }
}
