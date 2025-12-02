package gr.aueb.cf.cf9.ch6;

public class ArrayCircularRotation {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
        int[] shifted = shiftRightBy(arr, 2);

    printArray(arr);
    System.out.println();
    printArray(shifted);

    }


    public static int[] shiftRightBy(int[] arr, int offset) {
        if (arr == null) return new int[0];
        if (offset < 0) return new int[0];

        int[] rotated = new int[arr.length];

        for (int i = 0; i <arr.length; i++){
            rotated[(i + offset) % arr.length] = arr[i];
            System.out.println("i : "+ i + ", offset: "+offset);
            System.out.println("i + offset: "+ (i + offset) + ", array length: "+arr.length);
            System.out.println("(i + offset) % arr.length: "+((i + offset) % arr.length));
            System.out.println("---------------------------------------------");
        }
        return rotated;
    }

    public static void printArray(int[] arr) {
        for (int item : arr) {
            System.out.print(item + " ");
        }
    }
}
