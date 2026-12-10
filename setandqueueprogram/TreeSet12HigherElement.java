import java.util.*;

public class TreeSet12HigherElement {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>(Arrays.asList(10, 20, 30, 40));
        System.out.println("Higher than 20: " + numbers.higher(20));
    }
}
