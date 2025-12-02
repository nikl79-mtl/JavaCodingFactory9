package gr.aueb.cf.cf9.ch2;

public class ModulousApp {
    public static void main(String[] args) {
        // Dividend
        int a = 2;

        // Divisor
        int b = 7;

        // Mod
        int k = a % b;
        System.out.println(a+" % " + b + " = " + k);

        // Dividend
        a = 15;

        // Divisor
        b = 8;

        // Mod
        k = a % b;
        System.out.println(a+" % " + b + " = " + k);

    }
/**
    public static int modulousNik(int dividend, int divisor) {
        int remainder = divisor + 1;
        int i = 1;
        while (remainder <= divisor){}

            return remainder;
        }
*/
    }

