package gr.aueb.cf.cf9.ch3;

/**
 * Calculates the absolute value of an integer eg for -5 the absolute value is 5. For 5 it is 5 as well.
 */



import java.util.Scanner;

public class AbsTenary {
    public static void main(String[] args) {
        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int abs = 0;


        //Data input
        System.out.println("Please enter a number:");
        num = scanner.nextInt();


        //Data processing / expressions

        abs = num >= 0 ? num : -num;

        //Data Output
        System.out.printf("The absolute value of %d is %d! \n", num, abs);

    }
}
