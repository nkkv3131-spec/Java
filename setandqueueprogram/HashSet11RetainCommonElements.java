import java.util.*;

public class HashSet11RetainCommonElements {
    public static void main(String[] args) {
        Set<String> first = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        Set<String> second = new HashSet<>(Arrays.asList("Blue", "Yellow", "Green"));
        first.retainAll(second);
        System.out.println("Common elements: " + first);
    }
}
