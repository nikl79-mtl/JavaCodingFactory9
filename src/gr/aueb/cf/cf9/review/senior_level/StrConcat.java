package gr.aueb.cf.cf9.review.senior_level;

import java.util.Scanner;

/**
 * String Concatenation demo for strings and integers
 */

public class StrConcat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String firstName = "";
        String lastName = "";
        int age = 0;
        System.out.println("Please enter first name:");
        firstName = scanner.nextLine();
        System.out.println("Please enter last name:");
        lastName = scanner.nextLine();
        System.out.println("Please enter age:");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid age:");
            scanner.nextLine(); // discard invalid input
        }
        age = scanner.nextInt();

        String result = concatParts(firstName, lastName, age);
        System.out.println(result);
    }

    /**
     * Concatenates first name, last name and age into a single string.
     * @param firstName The first name of the person.
     * Must not be null.
     * @param lastName The last name of the person.
     * Must not be null.
     * @param age The age of the person.
     * Must be a non-negative integer.
     * @return A formatted string containing the full name and age.
     */

    public static String concatParts(String firstName, String lastName, int age) {
        return String.format("Name: %s %s, Age: %d", firstName, lastName, age);
    }
}

