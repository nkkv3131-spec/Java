import java.util.*;

public class LinkedList04ReverseIteration {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue"));
        Iterator<String> it = colors.descendingIterator();
        while (it.hasNext()) System.out.println(it.next());
    }
}
