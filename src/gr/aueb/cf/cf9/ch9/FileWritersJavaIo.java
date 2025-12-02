package gr.aueb.cf.cf9.ch9;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * FileWriter demo using java.io package
 */

public class FileWritersJavaIo {
    public static void main(String[] args) {
        //File file = new File("C:/Users/koliosn/IdeaProjects/CodingFactory9/src/gr/aueb/cf/cf9/ch9/test.txt");


        try (PrintStream ps = new PrintStream("C:/Users/koliosn/IdeaProjects/CodingFactory9/src/gr/aueb/cf/cf9/ch9/fileps.txt");){
            //fileWriter(file.getAbsolutePath());
            sayHello(System.out);
            sayHello(ps);
        } catch (IOException e){
            System.out.println("The file was not created or some error occured during writing");;
        }
    }

    public static void fileWriter(String file) throws IOException {
        try (FileWriter fw = new FileWriter(file,StandardCharsets.UTF_8)){
            fw.write("Hello World");
            fw.flush();
        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }

    public static void bufferedWriter(String file) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file,StandardCharsets.UTF_8))){
            bw.write("Hello World");
            bw.flush();
        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }

    public static void printStream(String file) throws IOException {
        try (PrintStream ps = new PrintStream(file)){
            ps.println("Hello World");
            ps.flush();
        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }

    public static void printWriter(String file) throws IOException {
        try (PrintWriter pw = new PrintWriter(file)){
            pw.println("Hello Coding");
            pw.flush();
        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }

    public static void sayHello(PrintStream ps) {
        ps.println("Hello Coding Factory\n");
    }

}
