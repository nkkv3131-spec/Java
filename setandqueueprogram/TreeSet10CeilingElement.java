import java.util.*;

public class TreeSet10CeilingElement {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>(Arrays.asList(10, 20, 30, 40));
        System.out.println("Ceiling of 25: " + numbers.ceiling(25));
    }
}
