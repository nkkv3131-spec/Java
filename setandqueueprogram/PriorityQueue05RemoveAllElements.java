import java.util.*;

public class PriorityQueue05RemoveAllElements {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        queue.clear();
        System.out.println(queue);
    }
}
