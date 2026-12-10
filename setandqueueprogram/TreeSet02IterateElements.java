import java.util.*;

public class TreeSet02IterateElements {
    public static void main(String[] args) {
        TreeSet<String> colors = new TreeSet<>(Arrays.asList("Red", "Green", "Blue"));
        for (String color : colors) {
            System.out.println(color);
        }
    }
}
