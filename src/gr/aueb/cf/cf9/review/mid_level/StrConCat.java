package gr.aueb.cf.cf9.review.mid_level;

/**
 * String Concatenation demo for string and integer concatenation.
 */

public class StrConCat {
    public static void main(String[] args) {
        String firstName = "John";
        String lastName = "Doe";
        int age = 30;
        String fullInfo = concatParts(firstName, lastName, age);
        System.out.println(fullInfo);
    }

    public static String concatParts(String firstName, String lastName, int age) {
        // Using String.format()
        String fullInfo = String.format("Name: %s %s, Age: %d", firstName, lastName, age);
        return fullInfo;
    }

}

