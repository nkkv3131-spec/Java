import java.io.File;

public class CheckPermissions {
    public static void main(String[] args) {
        File file = new File("test.txt");
        if (!file.exists()) {
            System.out.println("File not found: " + file.getAbsolutePath());
            return;
        }
        System.out.println("Read Permission: " + file.canRead());
        System.out.println("Write Permission: " + file.canWrite());
    }
}
