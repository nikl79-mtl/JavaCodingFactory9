package gr.aueb.cf.cf9.ch7;

public class StrTraverse {
    public static void main(String[] args) {
        String str = "Coding Factory";

        // Traverse using charAt()
        for (int i = 0; i < str.length(); i++) {
            System.out.print(str.charAt(i) + " ");
        }
        System.out.println();

        //Print the reversed String using charAt()
        for (int i = str.length() - 1; i >= 0; i--) {
            System.out.print(str.charAt(i) + " ");
        }

        System.out.println();


    }
}
