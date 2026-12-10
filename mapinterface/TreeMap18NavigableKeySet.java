import java.util.*;

public class TreeMap18NavigableKeySet {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Ten");
        map.put(20, "Twenty");
        map.put(30, "Thirty");
        NavigableSet<Integer> keys = map.navigableKeySet();
        System.out.println("Navigable key set: " + keys);
    }
}
