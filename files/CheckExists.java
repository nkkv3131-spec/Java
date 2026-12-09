import java.io.File;

public class CheckExists {
    public static void main(String[] args) {
        File file = new File("test.txt");
        System.out.println(file.exists()
            ? "File or directory exists."
            : "File or directory does not exist.");
    }
}
