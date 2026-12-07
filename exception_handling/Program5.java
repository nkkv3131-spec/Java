import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Program5 {
    static void checkFile(String filename) throws FileNotFoundException {
        try (Scanner sc = new Scanner(new File(filename))) {
            if (!sc.hasNextLine()) {
                throw new IllegalArgumentException("File is empty");
            }

            System.out.println("File content:");
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        }
    }

    public static void main(String[] args) {
        try {
            checkFile("sample.txt");
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
