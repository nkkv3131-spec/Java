import java.util.*;

public class HashSet04EmptyHashSet {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        set.clear();
        System.out.println(set);
    }
}
