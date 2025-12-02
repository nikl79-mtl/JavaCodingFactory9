package gr.aueb.cf.cf9.ch8;

import java.util.Scanner;

/**
 * {@link NumberFormatException} demo happens when the parsing of a string to a number
 * fails due to incompatible characters
 */

public class NumberExceptionApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String strNum = "";
        int num = 0;

        System.out.println("Please insert a number");
        //strNum = scanner.nextLine();
        while (!isInteger(strNum = scanner.nextLine())) {
            System.out.println("Error: Please insert a valid integer");
        }

        num = Integer.parseInt(strNum);
        System.out.println("The number is: " + num);
   }

   /**
    * Checks if a string represents a valid integer
    * @param s the string to check
    * @return true if s is a valid integer, false otherwise
    */
   public static boolean isInteger(String s) {
        return s.matches("-?[0-9]+]");
       }

}
