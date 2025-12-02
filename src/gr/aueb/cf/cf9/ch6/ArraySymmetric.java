package gr.aueb.cf.cf9.ch6;

/**
 * Ελέγχει αν ένας πίνακας ακεραίων
 * είναι συμμετρικός ή όχι. Συμμετρικός
 * είναι ένας πίνακας αν διαβάζεται το ίδιο
 * από την αρχή και το τέλος.
 * Για παράδειγμα, [1, 2, 3, 3, 2, 1]
 * [1, 2, 3, 2, 1]
 *
 */
public class ArraySymmetric {

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 5, 3, 2, 1 };
        boolean isSymmetric = isArraySymmetric(arr);
        if (isSymmetric) {
            System.out.println("It IS symmetric");
        }
        else {
            System.out.println("It IS NOT symmetric");
        }

    }

    public static boolean isArraySymmetric(int[] arr) {
        // boolean isSymmetric = true;

        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            System.out.println(i + ":" + j);
            System.out.println(arr[i] + ":" + arr[j]);
            if (arr[i] != arr[j]) {
//                isSymmetric = false;
//                break;
                return false;
            }
        }
        // return isSymmetric;
        return true;
    }

}