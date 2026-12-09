import java.util.*;

public class LinkedList03IterateFromPosition {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        ListIterator<String> it = colors.listIterator(2);
        while (it.hasNext()) System.out.println(it.next());
    }
}
