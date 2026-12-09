import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CompareFiles {
    public static void main(String[] args) throws IOException {
        Path file1 = Path.of("file1.txt");
        Path file2 = Path.of("file2.txt");

        if (!Files.exists(file1) || !Files.exists(file2)) {
            System.out.println("Please create file1.txt and file2.txt in this folder.");
            return;
        }

        int result = Files.readString(file1).compareTo(Files.readString(file2));
        if (result == 0) System.out.println("Both files are equal.");
        else if (result < 0) System.out.println("File 1 is lexicographically smaller.");
        else System.out.println("File 2 is lexicographically smaller.");
    }
}
