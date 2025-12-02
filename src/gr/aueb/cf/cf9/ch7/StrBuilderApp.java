package gr.aueb.cf.cf9.ch7;

/**
 * Concat becomes efficient with StringBuilder
 */

public class StrBuilderApp {
    public static void main(String[] args) {
        String concatStr = "";
        long timeStart = 0L;
        long timeEnd = 0L;
        double elapsedTime = 0.0;

        timeStart = System.currentTimeMillis();
        for (int i = 0; i < 100000; i++) {
            concatStr += i;
        }
        timeEnd = System.currentTimeMillis();
        elapsedTime = (timeEnd - timeStart) / 1000.0;
        System.out.printf("Elapsed time with String: %.3f seconds.%n", elapsedTime);

        //StringBuilder
        StringBuilder sb = new StringBuilder(); //String builder is mutable
        timeStart = System.currentTimeMillis();
        for (int i = 0; i < 100000; i++) {
            sb.append(i);
        }
        String resultStr = sb.toString();
        timeEnd = System.currentTimeMillis();
        elapsedTime = (timeEnd - timeStart) / 1000.0;
        System.out.printf("Elapsed time with StringBuilder: %.3f seconds.%n", elapsedTime);


    }
}
