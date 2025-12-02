package gr.aueb.cf.cf9.ch7;

public class StrEtc {
    public static void main(String[] args) {
        String s = "Coding Factory";
        // Traverse using toCharArray()
        char[] charArray = s.toCharArray();
        for (char c : charArray) {
            System.out.print(c + " ");
        }
        System.out.println("\u2764");

        //Replace
        String firstName = "Maria-Helen";
        String simpleName = firstName.replace('-', ' ');
        firstName = firstName.replace('-', ' ');
        System.out.println(simpleName);


        //Concat
        String lastName = "Smith";
        String fullName = simpleName.concat(" ").concat(lastName);
        System.out.println(fullName);

    }
}
