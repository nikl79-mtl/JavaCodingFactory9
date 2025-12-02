package gr.aueb.cf.cf9.ch3;

import java.util.Scanner;

/**
 * The user tries to guess a secret number
 */



public class SecretApp {
    public static void main(String[] args) {
        //Declare and initialise vars
        Scanner scanner = new Scanner(System.in);
        final int SECRET = 42;
        int num = 0;


        do {
            System.out.println("Please guess the secret number: ");
            num = scanner.nextInt();
            if (num == SECRET) {
                System.out.println("You guessed the secret number");
            } else {
                System.out.println("You did not guess the secret number");
            }
        } while (num != SECRET);

        //Data Output
        System.out.println("Thank you for using or programm!");

    }
}





//Data processing / expressions
//if (num == SECRET) {
//    System.out.println("You guessed the secret number");
//} else {
//    System.out.println("You did not guess the secret number");
//}

//Data processing / expressions