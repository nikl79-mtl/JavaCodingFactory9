package gr.aueb.cf.cf9.ch2;

public class TypeCastApp {
    public static void main(String[] args) {
        long myLong = 2_147_483_648_357L;
        int myInt = (int) myLong;
        System.out.println("my long is: "+myLong);
        System.out.println("my int is: "+myInt);
    }
}
