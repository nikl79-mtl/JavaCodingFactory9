package gr.aueb.cf.cf9.ch9;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * NIO Read Write demo
 */


public class NioReadWrite {
    public static void main(String[] args) {
        Path source = Path.of("C:/Users/koliosn/IdeaProjects/CodingFactory9/src/gr/aueb/cf/cf9/ch9/moto.jpg");
        Path target = Path.of("C:/Users/koliosn/IdeaProjects/CodingFactory9/src/gr/aueb/cf/cf9/ch9/nio-moto.jpg");
        Path textTarget = Path.of("C:/Users/koliosn/IdeaProjects/CodingFactory9/src/gr/aueb/cf/cf9/ch9/test.txt");
        try {
            textWriter(textTarget);
            textReader(textTarget);
            binaryReadWrite(source, target);
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void textWriter(Path path) throws IOException {
        Files.createDirectories(path.getParent());
        Files.writeString(
                path,
                "\nHello Coding Factory 9 NIO!",
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
    }

    public static void textReader(Path path) throws IOException {
        String text = Files.readString(
                path,
                StandardCharsets.UTF_8
        );
        System.out.println(text);
    }

    public static void binaryReadWrite(Path source, Path target) throws IOException {
        try(        var sourceStream = Files.newInputStream(source);   //syntactic sugar defining a var without defining its type
                    var targetStream = Files.newOutputStream(target);) {
            sourceStream.transferTo(targetStream);
        }
        catch (IOException e) {
            e.printStackTrace();
            throw e;
        }


    }



}
