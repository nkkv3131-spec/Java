import java.util.*;

public class TreeSet15PollLast {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>(Arrays.asList(10, 20, 30));
        System.out.println("Removed last: " + numbers.pollLast());
        System.out.println("Remaining: " + numbers);
    }
}
