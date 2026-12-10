import java.util.*;

public class PriorityQueue07CompareTwoQueues {
    public static void main(String[] args) {
        PriorityQueue<Integer> first = new PriorityQueue<>(Arrays.asList(10, 20, 30));
        PriorityQueue<Integer> second = new PriorityQueue<>(Arrays.asList(30, 10, 20));
        System.out.println("Same elements: " + (first.containsAll(second) && second.containsAll(first)));
    }
}
