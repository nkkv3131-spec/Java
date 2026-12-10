import java.util.*;

public class PriorityQueue11ConvertToString {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        String representation = queue.toString();
        System.out.println(representation);
    }
}
