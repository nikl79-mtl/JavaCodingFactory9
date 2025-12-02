package gr.aueb.cf.cf9.ch5;

public class RecursivePower {
    public static void main(String[] args) {

    }

    public static int power(int base, int n){
        if (n == 0){
            return 1;
        }
        return n*power(base, n-1);
        // return n == 1 ? 1 : n*power(n-1)

    }

}
