public class Program1 {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;

            if (b == 0) {
                throw new ArithmeticException("Division by zero is not allowed");
            }

            System.out.println(a / b);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
