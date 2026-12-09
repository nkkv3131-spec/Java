import java.io.File;

public class CheckFileDirectory {
    public static void main(String[] args) {
        File path = new File("C:/Users/nikhi/OneDrive/Desktop/java btach_06/files");

        if (path.isDirectory()) System.out.println("It is a directory.");
        else if (path.isFile()) System.out.println("It is a file.");
        else System.out.println("Path does not exist.");
    }
}
