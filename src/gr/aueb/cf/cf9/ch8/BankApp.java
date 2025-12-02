package gr.aueb.cf.cf9.ch8;

import java.time.LocalDateTime;
import java.util.Scanner;

/**
 * Bank application demo with deposit method only
 */


public class BankApp {
    static double balance = 0.0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double amount = -100.0;

        try {
            //System.out.println("Please insert amount to deposit:");
            //amount = scanner.nextDouble();
            deposit(amount);
            System.out.println("Deposit successful. New balance: " + balance);
        } catch (Exception e) {
            System.out.println("Deposit of a negative amount is not possible my friend  :( ");
        }
    }

    public static void deposit(double amount) throws Exception{
        try {
            if (amount <= 0) throw new Exception("Deposit method exception: Deposit amount cannot be negative.");
            balance += amount;
            // logging
        } catch (Exception e) {
            System.err.println(LocalDateTime.now() + " : " + e.getMessage());
            throw e;    // Throw the exception to main. If this is ommited main will not be aware of the exception.
        }
    }






}
