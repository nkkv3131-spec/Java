import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReadLineByLine {
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(Path.of("test.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) System.out.println(line);
        }
    }
}
