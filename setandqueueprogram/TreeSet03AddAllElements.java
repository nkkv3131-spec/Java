import java.util.*;

public class TreeSet03AddAllElements {
    public static void main(String[] args) {
        TreeSet<String> first = new TreeSet<>(Arrays.asList("Red", "Green"));
        TreeSet<String> second = new TreeSet<>(Arrays.asList("Blue", "Yellow"));
        first.addAll(second);
        System.out.println(first);
    }
}
