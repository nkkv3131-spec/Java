import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class WriteReadFile {
    public static void main(String[] args) throws IOException {
        Path path = Path.of("test.txt");
        String text = "Hello Java!\nWelcome to File Handling.";
        Files.writeString(path, text);
        System.out.println("Data written successfully.");
        System.out.println(Files.readString(path));
    }
}
