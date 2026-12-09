import java.util.*;

public class LinkedList05InsertAtPosition {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Blue"));
        colors.add(1, "Green");
        System.out.println(colors);
    }
}
