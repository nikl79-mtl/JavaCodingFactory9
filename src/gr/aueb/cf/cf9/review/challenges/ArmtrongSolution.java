package gr.aueb.cf.cf9.review.challenges;

import java.util.Scanner;

/**
 * Ένας αριθμός Armstrong είναι ένας αριθμός
 * που είναι ίσος με το άθροισμα των ψηφίων του
 * όπου το κάθε ψηφίο έχει υψωθεί στη δύναμη του
 * αριθμού των ψηφίων.
 *
 * Για παράδειγμα, 153 = 1^3 + 5^3 + 3^3
 */
public class ArmtrongSolution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num = 0;
        int initialNum   = 0;
        int numberOfDigits = 0;
        int digit = 0;
        int sum = 0;

        System.out.println("Please enter a number: ");
        num = scanner.nextInt();

        System.out.println("You typed: " + num);

        numberOfDigits = String.valueOf(num).length();

        System.out.println(num + " has " + numberOfDigits + " digits.");

        initialNum = num;

        System.out.println("Starting iterations: ");
        System.out.println("----------------------------------");

        while (num != 0) {
            System.out.print("digit = "+ num +" % 10: ");
            digit = num % 10;
            System.out.println(digit);
            System.out.print("sum += (int) Math.pow(" + digit + ", " + numberOfDigits + "): ");
            sum += (int) Math.pow(digit, numberOfDigits);
            System.out.println(sum);
            System.out.print(num + " /= 10: ");
            num /= 10;
            System.out.println(num);
            System.out.println("----------------------------------\n");
        }

        System.out.printf("%d%s Armstrong\n", initialNum, (sum == initialNum) ? " is" : " is not");
    }
}