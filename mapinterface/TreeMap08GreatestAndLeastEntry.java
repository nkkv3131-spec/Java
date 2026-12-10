import java.util.*;

public class TreeMap08GreatestAndLeastEntry {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(20, "Twenty");
        map.put(10, "Ten");
        map.put(30, "Thirty");
        System.out.println("Greatest entry: " + map.lastEntry());
        System.out.println("Least entry: " + map.firstEntry());
    }
}
