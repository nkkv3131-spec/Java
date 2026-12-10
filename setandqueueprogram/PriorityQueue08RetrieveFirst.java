import java.util.*;

public class PriorityQueue08RetrieveFirst {
    public static void main(String[] args) {
        PriorityQueue<Integer> queue = new PriorityQueue<>(Arrays.asList(30, 10, 20));
        System.out.println("Head element: " + queue.peek());
        System.out.println("Queue remains: " + queue);
    }
}
