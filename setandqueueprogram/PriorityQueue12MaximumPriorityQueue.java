import java.util.*;

public class PriorityQueue12MaximumPriorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> maxQueue = new PriorityQueue<>(Collections.reverseOrder());
        maxQueue.addAll(Arrays.asList(10, 40, 20, 30));
        System.out.println("Elements removed in descending priority order:");
        while (!maxQueue.isEmpty()) {
            System.out.println(maxQueue.poll());
        }
    }
}
