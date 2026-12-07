import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Program4 {
    static void checkNumbers(String filename) throws FileNotFoundException {
        try (Scanner sc = new Scanner(new File(filename))) {
            while (sc.hasNext()) {
                if (!sc.hasNextInt()) {
                    throw new IllegalArgumentException("Invalid integer in file: " + sc.next());
                }

                int num = sc.nextInt();
                if (num > 0) {
                    throw new ArithmeticException("Positive number found: " + num);
                }
            }
        }

        System.out.println("No positive numbers found");
    }

    public static void main(String[] args) {
        try {
            checkNumbers("numbers.txt");
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
