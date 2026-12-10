import java.util.*;

public class TreeMap07SortKeysComparator {
    public static void main(String[] args) {
        Comparator<Integer> descending = Comparator.reverseOrder();
        TreeMap<Integer, String> map = new TreeMap<>(descending);
        map.put(101, "Ravi");
        map.put(103, "Arun");
        map.put(102, "Priya");
        System.out.println("Keys sorted in descending order: " + map);
    }
}
