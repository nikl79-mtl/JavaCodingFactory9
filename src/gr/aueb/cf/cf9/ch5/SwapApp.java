package gr.aueb.cf.cf9.ch5;

/**
 * Swap values of two vars
 *
 */


public class SwapApp {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.printf("a is %d, b is %d \n", a, b);

        swap (a,b);

        System.out.printf("a is %d, b is %d \n", a, b);


    }

    public static void swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;
        System.out.printf("a is %d, b is %d \n", a, b);
    }
}
