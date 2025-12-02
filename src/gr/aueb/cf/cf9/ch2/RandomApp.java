package gr.aueb.cf.cf9.ch2;

/**
 * Produces a random int between 1-6 just like a dice
 */


public class RandomApp {
    public static void main(String[] args) {
        int dice = 0;
        dice = (int) (Math.random() * 6) + 1;
        System.out.println("The dice number this time is: " + dice);
    }
}
