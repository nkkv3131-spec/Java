import java.util.*;

public class PriorityQueue03AddAllElements {
    public static void main(String[] args) {
        PriorityQueue<Integer> first = new PriorityQueue<>(Arrays.asList(10, 30));
        PriorityQueue<Integer> second = new PriorityQueue<>(Arrays.asList(20, 40));
        first.addAll(second);
        System.out.println(first);
    }
}
