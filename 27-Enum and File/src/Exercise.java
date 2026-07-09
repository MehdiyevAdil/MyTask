import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Exercise {
    //io

    public static void main(String[] args) throws IOException {
        //copyFileNIO("C:/Users/User/Desktop/FOTO1.jpeg", "C:/Users/User/Desktop/Foto2.jpeg");
        writeFileIO("C:/Users/User/Desktop/Exrcise27.txt", "Hello Babe");
    }

    public static void copyFileNIO(String source, String target) throws IOException {
        Path path = Paths.get(source); //fayli oxuyuruq
        byte[] bytes = Files.readAllBytes(path);
        System.out.println(bytes.length);
        //fileni kopyalayiriq
        Path path2 = Paths.get(target);// fayli yaziriq
        Files.write(path2, bytes);
    }

    //try-with-resources
    public static void writeFileIO(String fileName, String text) {

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write(text);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void readFileIO(String fileName) throws IOException {
        try (FileReader fileReader = new FileReader(fileName)) {
            int character;
            do{
                character = fileReader.read();
                System.out.println((char) character);
            }
            while (character != -1);
        }
    }
}
