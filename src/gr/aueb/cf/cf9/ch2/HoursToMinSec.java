package gr.aueb.cf.cf9.ch2;

import java.util.Locale;
import java.util.Scanner;

/**
 * Calculates hours to minutes and seconds for a given amount of hours
 */


public class HoursToMinSec {
    public static void main(String[] args) {
        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int timeInHours = 0;
        int timeInMins = 0;
        int timeInSecs = 0;
        final int MINUTES_IN_HOUR = 60;
        final int SECONDS_IN_MIN = 60;

        System.out.println("How much time in hours?");
        timeInHours = scanner.nextInt();
        timeInMins = timeInHours * MINUTES_IN_HOUR;
        timeInSecs = timeInMins * SECONDS_IN_MIN;

        System.out.printf(Locale.US, "%d hours are %d minutes and %,d seconds \n", timeInHours, timeInMins, timeInSecs);
        System.out.printf(Locale.forLanguageTag("el"), "%d hours are %d minutes and %,d seconds \n", timeInHours, timeInMins, timeInSecs);


    }
}
