import java.util.*;

public class PriorityQueue10ConvertToArray {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Arrays.asList("Red", "Green", "Blue"));
        Object[] array = queue.toArray();
        System.out.println(Arrays.toString(array));
    }
}
