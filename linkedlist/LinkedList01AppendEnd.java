import java.util.*;

public class LinkedList01AppendEnd {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green"));
        colors.add("Blue");
        System.out.println(colors);
    }
}
