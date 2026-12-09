import java.util.*;

public class LinkedList13RemoveFirstLast {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue"));
        colors.removeFirst();
        colors.removeLast();
        System.out.println(colors);
    }
}
