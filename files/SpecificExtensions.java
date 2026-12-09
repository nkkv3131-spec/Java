import java.io.File;

public class SpecificExtensions {
    public static void main(String[] args) {
        File folder = new File("C:/Users/nikhi/OneDrive/Desktop/java btach_06/files");
        File[] files = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".txt"));

        if (files == null) {
            System.out.println("Directory not found or cannot be accessed.");
            return;
        }

        for (File file : files) {
            if (file.isFile()) System.out.println(file.getName());
        }
    }
}
