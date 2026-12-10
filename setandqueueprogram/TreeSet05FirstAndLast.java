import java.util.*;

public class TreeSet05FirstAndLast {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>(Arrays.asList(10, 5, 20, 15));
        System.out.println("First: " + numbers.first());
        System.out.println("Last: " + numbers.last());
    }
}
