package gr.aueb.cf.cf9.ch7;

/**
 * Splits a string array into substrings based on spaces.
 */


public class StrSplit {
    public static void main(String[] args) {
        String s = "Athens University of Economics and Business";
        String[] tokens;

        //tokens = s.split(" ");
        tokens = s.split(" +"); // regex for one or more spaces

        for (String token : tokens) {
            System.out.println(token);
        }
    }
}
