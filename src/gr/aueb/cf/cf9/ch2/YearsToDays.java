package gr.aueb.cf.cf9.ch2;

import java.util.Scanner;

/**
 * the users provides their age in years and the programm returns the age in days. We assume that one year is 365 days.
 */


public class YearsToDays {
    public static void main(String[] args) {
        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int ageInYears = 0;
        int ageInDays = 0;
        final int DAYS_IN_YEAR = 365;

        System.out.println("What is your age in years?");
        ageInYears = scanner.nextInt();

        ageInDays = ageInYears * DAYS_IN_YEAR;

        System.out.printf("If your age in years is %d then your age in days is %d \n", ageInYears, ageInDays);

    }
}
