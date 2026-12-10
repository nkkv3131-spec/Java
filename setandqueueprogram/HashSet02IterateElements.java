import java.util.*;

public class HashSet02IterateElements {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        for (String color : set) {
            System.out.println(color);
        }
    }
}
