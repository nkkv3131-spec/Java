import java.util.Scanner;

public class Program2 {
    static void checkEven(int num) {
        if (num % 2 != 0) {
            throw new ArithmeticException("Number is odd");
        }
        System.out.println("Number is even");
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();
            checkEven(num);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
