import java.util.*;

public class TreeSet13LowerElement {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>(Arrays.asList(10, 20, 30, 40));
        System.out.println("Lower than 20: " + numbers.lower(20));
    }
}
