package gr.aueb.cf.cf9.ch7;

public class CharCount {
    public static void main(String[] args) {
    }


    public int countChars(String str) {
        if (str == null) {
            return 0;
        }
        String s = "Hello World!";
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            count++;
        }

        System.out.println("Number of characters: " + count);
        return count;
    }
}
