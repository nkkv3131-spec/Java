import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileToArray {
    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Path.of("test.txt"));
        String[] array = lines.toArray(new String[0]);
        for (String line : array) System.out.println(line);
    }
}
