package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * Displays a menu untill the user chooses exit
 */



public class MenuApp {
    public static void main(String[] args) {

        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        int choice = 1;

        //Data input
        do {
            System.out.println("Please change one of the following:");
            System.out.println("1. Insert Application");
            System.out.println("2. Deletion of Application");
            System.out.println("3. Exit");
            choice = scanner.nextInt();
        } while (choice != 3);

        int choice2 = 0;
        while (true) {
            System.out.println("Please change one of the following:");
            System.out.println("1. Insert Application");
            System.out.println("2. Deletion of Application");
            System.out.println("3. Exit");
            choice = scanner.nextInt();
            if (choice == 3) {
                break;
            }


            //Data Output
            System.out.println("Thank you for using this program!");

        }
    }
}