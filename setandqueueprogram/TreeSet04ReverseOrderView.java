import java.util.*;

public class TreeSet04ReverseOrderView {
    public static void main(String[] args) {
        TreeSet<String> colors = new TreeSet<>(Arrays.asList("Red", "Green", "Blue"));
        NavigableSet<String> reverse = colors.descendingSet();
        System.out.println(reverse);
    }
}
