import java.util.*;

public class PriorityQueue04InsertElement {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>();
        queue.add("Red");
        queue.add("Green");
        queue.offer("Blue");
        System.out.println(queue);
    }
}
