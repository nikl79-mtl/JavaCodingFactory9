package gr.aueb.cf.cf9.ch3;

/**
 * prints ten stars horizontally
 */


public class PrintTenStars {
    public static void main(String[] args) {

        int starsPrinted = 1;

        while (starsPrinted <= 10) {
            System.out.print("*");
            starsPrinted++;
        }

    }
}
