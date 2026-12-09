import java.util.*;

public class LinkedList09InsertCollectionAtPosition {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Yellow"));
        colors.addAll(1, Arrays.asList("Green", "Blue"));
        System.out.println(colors);
    }
}
