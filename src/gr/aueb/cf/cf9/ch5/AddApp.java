package gr.aueb.cf.cf9.ch5;

/**
 * Addition demo
 */

public class AddApp {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 5;
        int sum = 0;
        sum = add(num1, num2);
        System.out.printf("Sum is %d", sum);
    }

    public static int add(int a, int b) {
        //int sum = 0;
        //sum = a + b;
        //return sum;
        // can also be
        return a + b;
    }

}
