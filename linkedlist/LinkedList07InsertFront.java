import java.util.*;

public class LinkedList07InsertFront {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Green", "Blue"));
        colors.addFirst("Red");
        System.out.println(colors);
    }
}
