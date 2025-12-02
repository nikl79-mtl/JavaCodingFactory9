package gr.aueb.cf.cf9.review.junior_level;

public class ArrayMax {

    public static void main(String[] args) {
        int[] a = {3, 5, 7, 2, 8, -1, 4};
        int m = a[0];

        for (int i = 1; i < a.length; i++) {
            if (a[i] > m) {
                m = a[i];
            }
        }


        System.out.println("Max value: " + m);
    }
}
