import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Program3 {
    static void readFile(String filename) throws FileNotFoundException {
        try (Scanner sc = new Scanner(new File(filename))) {
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        }
    }

    public static void main(String[] args) {
        try {
            readFile("sample.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Exception caught: File not found");
        }
    }
}
