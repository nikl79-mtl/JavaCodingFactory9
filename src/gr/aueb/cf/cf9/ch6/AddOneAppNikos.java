package gr.aueb.cf.cf9.ch6;

public class AddOneAppNikos {
    public static void main(String[] args) {
        int[] arr = { 9, 2, 3, 9, 3, 2, 1, 9 };
        System.out.print("  ");
        printArray(arr);
        System.out.println();
        int[] arrPlusOne = addOne(arr);
        printArray(arrPlusOne);
    }

    public static int[] addOne(int[] arr) {
        int carry = 0;
        int[] returnArray = new int[arr.length+1];
        for (int i = arr.length -1; i >=0 ; i--) {
            int currNewElement = arr[i] + 1 + carry;
            carry = 0;
            if (currNewElement >= 10) {
                currNewElement -= 10;
                carry = 1;
            }
            // System.out.println(i + " : " + arr[i] + " : " + currNewElement);
            returnArray[i+1] = currNewElement;
        }
        //System.out.println(carry);
        if (carry == 1){
            returnArray[0] = 1;
        }
        return returnArray;
    }

    public static void printArray(int[] arr) {
        for (int item : arr) {
            System.out.print(item + " ");
        }
    }
}
