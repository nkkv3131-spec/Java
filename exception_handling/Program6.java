import java.util.HashSet;
import java.util.Scanner;

public class Program6 {
    static void checkDuplicates(int[] numbers) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : numbers) {
            if (!set.add(num)) {
                throw new IllegalArgumentException("Duplicate number found: " + num);
            }
        }

        System.out.println("No duplicate numbers found");
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter how many numbers: ");
            int n = sc.nextInt();

            if (n < 0) {
                throw new IllegalArgumentException("Count cannot be negative");
            }

            int[] numbers = new int[n];
            System.out.println("Enter " + n + " integers:");

            for (int i = 0; i < n; i++) {
                numbers[i] = sc.nextInt();
            }

            checkDuplicates(numbers);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
