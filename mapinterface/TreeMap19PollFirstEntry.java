import java.util.*;

public class TreeMap19PollFirstEntry {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Ten");
        map.put(20, "Twenty");
        map.put(30, "Thirty");
        System.out.println("Removed least entry: " + map.pollFirstEntry());
        System.out.println("Remaining map: " + map);
    }
}
