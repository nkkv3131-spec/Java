import java.util.*;

public class PriorityQueue02IterateElements {
    public static void main(String[] args) {
        PriorityQueue<Integer> queue = new PriorityQueue<>(Arrays.asList(30, 10, 20, 40));
        for (Integer number : queue) {
            System.out.println(number);
        }
        System.out.println("Iteration order is not guaranteed to be sorted.");
    }
}
