import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LongestWord {
    public static void main(String[] args) throws IOException {
        String content = Files.readString(Path.of("test.txt"));
        String[] words = content.split("\\s+");
        String longest = "";

        for (String word : words) {
            word = word.replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "");
            if (word.length() > longest.length()) longest = word;
        }

        if (longest.isEmpty()) System.out.println("No words found.");
        else {
            System.out.println("Longest Word: " + longest);
            System.out.println("Length: " + longest.length());
        }
    }
}
