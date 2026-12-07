import java.util.Scanner;

public class Program7 {
    static void checkVowels(String str) {
        if (!str.matches("(?i).*[aeiou].*")) {
            throw new IllegalArgumentException("String does not contain vowels");
        }

        System.out.println("String contains vowels");
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String str = sc.nextLine();
            checkVowels(str);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
