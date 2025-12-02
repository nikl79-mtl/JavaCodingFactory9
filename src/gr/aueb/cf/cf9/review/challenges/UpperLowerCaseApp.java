package gr.aueb.cf.cf9.review.challenges;

import java.util.Scanner;

public class UpperLowerCaseApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        char ch = ' ';
        System.out.print("Please enter a string: ");
        String input = scanner.nextLine();


        for (int i = 0; i < input.length(); i++) {
            ch = input.charAt(i);
            if (Character.isLetter(ch)) {
                ch = i % 2 == 0 ? Character.toUpperCase(ch) : Character.toLowerCase(ch);
                sb.append(ch);
            }
        }
        System.out.println(sb.toString());
    }
}