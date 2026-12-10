import java.util.*;

public class PriorityQueue09RetrieveAndRemoveFirst {
    public static void main(String[] args) {
        PriorityQueue<Integer> queue = new PriorityQueue<>(Arrays.asList(30, 10, 20));
        System.out.println("Removed head: " + queue.poll());
        System.out.println("Remaining: " + queue);
    }
}
