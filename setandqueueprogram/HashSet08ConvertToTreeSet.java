import java.util.*;

public class HashSet08ConvertToTreeSet {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        TreeSet<String> treeSet = new TreeSet<>(set);
        System.out.println(treeSet);
    }
}
