package gr.aueb.cf.cf9.ch7;

public class StrIndexOf {
    public static void main(String[] args) {
        String cf = "Coding Factory";

        int positionOfo = cf.indexOf('o'); // first 'o'
        System.out.println("First position of 'o': " + positionOfo);

        int positionOfNexto = cf.indexOf('o', 2) ; //
        System.out.println("Next position of 'o': " + positionOfNexto);

        int positionOflasto = cf.lastIndexOf('o');
        System.out.println("Last position of 'o': " + positionOflasto);
    }

    // A method that returns the ending of a filename
    public static String getExtension(String filename) {
        int dotPosition = filename.lastIndexOf('.');

        if (dotPosition == -1) {
            return ""; // no extension found
        }

        return filename.substring(dotPosition + 1);
    }
}
