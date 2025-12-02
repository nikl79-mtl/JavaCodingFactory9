package gr.aueb.cf.cf9.review.challenges;

import java.util.Scanner;



/**
 * Cryptography application placeholder
 * cipher = (s.charAt(i) + prevCipher) % key;
 * decipher = (char) ((cipher-prevCipher + key)% key);
 *
 */

public class CryptographyApp {
    public static void main(String[] args) {

        String s = "Coding Factory#";
        final int KEY = 256;
        //final int KEY = 115487;

        String ciphered = cipher(s,KEY);
        System.out.println("\n\n\n------------------\nResult: " + ciphered);
        System.out.println("\n\n\n------------------\nResult: " + decipher(ciphered,KEY));


    }


    public static String cipher(String s, int key){
        int prevCipher;
        int cipher;
        StringBuilder cipherArray = new StringBuilder();


        prevCipher = s.charAt(0);
        cipherArray.append(prevCipher);
        cipherArray.append(" ");
        System.out.println("====================");
        for (int i = 1; i <s.length() ; i++) {
            if(s.charAt(i) == '#' ){
                cipherArray.append("-1");   // βάζουμε τελευταίο ακέραιο το -1
                break;
            }
            System.out.println("PrevCipher: " + prevCipher + " CharAt("+i+"): " + s.charAt(i) + "("+ (int) s.charAt(i)+")");
            System.out.print("cipher = (" + (int) s.charAt(i) + " + "+ prevCipher +") % " + key + " = ");
            cipher = (s.charAt(i) + prevCipher) % key;
            System.out.println(cipher);
            cipherArray.append(cipher);
            System.out.println("{" + cipherArray.toString() + "}");
            cipherArray.append(" ");
            prevCipher = cipher;
            System.out.println("====================");
        }
        return  cipherArray.toString();

    }

    public static String decipher (String s, int key){
        StringBuilder decipherArray = new StringBuilder();
        String[] tokens = s.split(" ");
        char decipher;
        int cipher;

        int prevCipher = Integer.parseInt(tokens[0]);
        decipher = (char) prevCipher;
        decipherArray.append(decipher);
        System.out.println("\n\n\n " + s);
        System.out.println("{" + decipherArray.toString() + "}");
        System.out.println("====================");

        for (int i = 1; i < tokens.length ; i++) {
            if(tokens[i].equals("-1")){
                decipherArray.append("#");
                break;
            }
            cipher =Integer.parseInt(tokens[i]);
            System.out.println("cipher: " + cipher + " prevCipher: " + prevCipher);
            System.out.print("(("+cipher+"-"+prevCipher+" + "+key+")% "+key+") = ");
            decipher = (char) ((cipher-prevCipher + key)% key);
            System.out.println((int)decipher + "("+decipher+")");
            decipherArray.append(decipher);
            System.out.println("{" + decipherArray.toString() + "}");
            prevCipher = cipher;
            System.out.println("====================");
        }
        return decipherArray.toString();
    }
}
