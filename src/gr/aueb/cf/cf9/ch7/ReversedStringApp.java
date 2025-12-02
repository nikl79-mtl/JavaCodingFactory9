package gr.aueb.cf.cf9.ch7;

/**
 * Απλή εφαρμογή που αντιστρέφει μια συμβολοσειρά.
 */

public class ReversedStringApp {
    public static void main(String[] args) {
        String str = "Coding Factory";
        String reversedStr = reverse(str);
        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + reversedStr);
    }

    /**
     * Αντιστρέφει τη δοθείσα συμβολοσειρά.
     *
     * @param str Η συμβολοσειρά προς αντιστροφή.
     * @return Η αντιστραμμένη συμβολοσειρά.
     */
    public static String reverse(String str) {
        if (str == null) return null;

        StringBuilder reversed = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed.append(str.charAt(i));
        }
        return reversed.toString();
    }

    public static String reverse2(String str) {
        if (str == null) return null;
        return new StringBuilder(str).reverse().toString();
    }
}
