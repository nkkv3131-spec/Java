import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class ReadByteArray {
    public static void main(String[] args) throws IOException {
        byte[] data = Files.readAllBytes(Path.of("test.txt"));
        System.out.println(Arrays.toString(data));
    }
}
