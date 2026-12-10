import java.util.*;

public class HashSet01AppendEnd {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>(Arrays.asList("Red", "Green"));
        set.add("Blue");
        System.out.println(set);
    }
}
