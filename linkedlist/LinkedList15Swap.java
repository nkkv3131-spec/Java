import java.util.*;

public class LinkedList15Swap {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue"));
        Collections.swap(colors, 0, 2);
        System.out.println(colors);
    }
}
