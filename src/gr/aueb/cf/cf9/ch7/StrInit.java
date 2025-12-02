package gr.aueb.cf.cf9.ch7;


public class StrInit {
    public static void main(String[] args) {
        String s1 = "Athens";
        String s2 = new String("Athens");
        String s3 = "";
        String s4 = null;

        boolean isEmpty = s3.isEmpty();
        System.out.println("isEmpty: " + isEmpty); // true

        System.out.println(s1); // true
        System.out.println("Length " + s1.length()); // true
        System.out.printf("City: %s \n", s1); // true
    }
}
