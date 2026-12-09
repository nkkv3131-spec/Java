import java.util.*;

public class LinkedList19RemoveAndReturnFirst {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue"));
        String removed = colors.removeFirst();
        System.out.println("Removed=" + removed + ", remaining=" + colors);
    }
}
