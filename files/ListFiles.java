import java.io.File;

public class ListFiles {
    public static void main(String[] args) {
        File folder = new File("C:/Users/nikhi/OneDrive/Desktop/java btach_06/files");
        String[] names = folder.list();

        if (names == null) {
            System.out.println("Directory not found or cannot be accessed.");
            return;
        }

        for (String name : names) {
            System.out.println(name);
        }
    }
}
