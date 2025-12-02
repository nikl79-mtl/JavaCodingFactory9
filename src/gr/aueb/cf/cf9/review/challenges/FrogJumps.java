package gr.aueb.cf.cf9.review.challenges;

import java.util.Scanner;
/**
 * A frog jumps from a point x to a point y where each jump is of fixed length j.
 * if x =10, y = 55 and each jump is of length j = 15,
 * So with given x, y and j return the amoun of jumps necessary to reach or surpass the destination y.
 *
 */


public class FrogJumps {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int start = 0;
        int dest = 0;
        final int jumpLength = 15;

        System.out.println("Please enter the starting point: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number:");
            scanner.nextLine();
        }
        start = scanner.nextInt();

        System.out.println("Please enter the destination point: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number:");
            scanner.nextLine();
        }
        dest = scanner.nextInt();

        int jumps = getFrogJumps(start, dest, jumpLength);
        System.out.printf("The frog needs %d jumps to reach or surpass the destination.%n", jumps);

    }

    public static int getFrogJumps(int x, int y, int j){
        if (x >= y) {
            return 0; // No jumps needed if starting point is already at or beyond the destination
        }
        int distance = y - x;
        return (int) Math.ceil(distance / (double) j); // Ceiling to account for partial jumps, ceil returns double
        //ceil rounds up to the nearest higher integer
    }

}
