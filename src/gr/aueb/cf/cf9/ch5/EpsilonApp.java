package gr.aueb.cf.cf9.ch5;

/**
 * Define an epsilon constant
 */

public class EpsilonApp {
    public static void main(String[] args) {
        final double EPSILON = 0.000005;
        double actual = 0.0;
        double expected = 1.0;

        for (int i = 1; i <= 10; i++) {
            actual = actual + 0.1; // actual += 0.1;
        }

        System.out.println("actual: " + actual);
        System.out.println("expected: " + expected);

        if (Math.abs(actual - expected) <= EPSILON) {
            System.out.println("They ARE equal");
        }
        else {
            System.out.println("They are NOT equal");
        }

    }
}
