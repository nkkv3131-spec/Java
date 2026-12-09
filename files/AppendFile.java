import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class AppendFile {
    public static void main(String[] args) throws IOException {
        Path path = Path.of("test.txt");
        Files.writeString(path, System.lineSeparator() + "This is appended text.",
            StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        System.out.println("Text appended successfully.");
    }
}
