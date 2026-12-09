import java.util.*;

public class LinkedList08InsertEnd {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green"));
        colors.addLast("Blue");
        System.out.println(colors);
    }
}
