package gr.aueb.cf.cf9.ch7;

/**
 * A palindrome is a string that can be red the same from the beginning and the end.
 */


public class Palindrome {
    public static void main(String[] args) {

    }

    public static boolean isPalindrome(String str) {
        String reversedStr = "";
        for (int i = 0, j= str.length() - 1; i < j ; i++, j--) {
            if (str.charAt(j) != str.charAt(i)) {;
                return false;
            }
        }
        return true;

    }



    public static boolean isPalindromeN(String str) {
        String reversedStr = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversedStr += str.charAt(i);
        }
        return str.equals(reversedStr);

    }
}
