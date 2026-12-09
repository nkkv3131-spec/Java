import java.util.*;

public class LinkedList26ReplaceElement {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue"));
        colors.set(1, "Orange");
        System.out.println(colors);
    }
}
