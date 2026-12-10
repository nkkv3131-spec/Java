import java.util.*;

public class TreeSet14PollFirst {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>(Arrays.asList(10, 20, 30));
        System.out.println("Removed first: " + numbers.pollFirst());
        System.out.println("Remaining: " + numbers);
    }
}
