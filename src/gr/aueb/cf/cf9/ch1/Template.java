package gr.aueb.cf.cf9.ch1;

import java.util.Scanner;

public class Template {
    public static void main(String[] args) {

        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int min = 0;
        char ch1 = 'A';
        char ch2 = '*';

        //Data input
        System.out.println("Please give me two numbers");
        num1 = scanner.nextInt();
        num2 = scanner.nextInt();

        //Data processing / expressions
        /**
         if (num1 > num2) {
         min = num2;
         } else {
         min = num1;
         }
         */

        min = num1 < num2 ? num1 : num2;

        for (int i = 1; i <=10; i++){
            System.out.println("i = " + i);
        }

        int count = 0;
        final int MAX = 100;

        for (;;) {
            System.out.println("forever");
            count++;
            if (count % 10 == 0) System.out.println();
            if (count == MAX) break;
        }



        //Data Output
        System.out.printf("between %d and %d the smallest number is %d! \n", num1, num2, min );

        System.out.println("ch1 = :" + ch1);
        System.out.println("ch2 = :" + ch2);

        System.out.printf("ch1 = %c, ordinal %d \n", ch1, (int) ch1);
        System.out.printf("ch1 = %c, ordinal %d \n", ch2, (int) ch2);


    }

}
