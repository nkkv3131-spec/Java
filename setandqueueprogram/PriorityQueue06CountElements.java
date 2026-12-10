import java.util.*;

public class PriorityQueue06CountElements {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println("Number of elements: " + queue.size());
    }
}
