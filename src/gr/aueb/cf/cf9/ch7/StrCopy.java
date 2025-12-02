package gr.aueb.cf.cf9.ch7;

/**
 *Copying Strings happens with copying the reference (shallow copy) because Strings are immutable
 */

public class StrCopy {
    public static void main(String[] args) {
        String s1 = "Coding";
        String s2 = s1; // shallow copy

        s2 = "Factory";

        System.out.println(s1); // Athens
        System.out.println(s2); // Piraeus


        //Substrings
        String s3 = s1.substring(1); // "oding"
        String s4 = s1.substring(1, 3); // "od"

        //Traverse a string with substring
        String s5 = "Coding Factory";
        for (int i = 0; i < s5.length(); i++) {
            System.out.println(s5.substring(i, i + 1));
        }
    }
}