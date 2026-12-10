import java.util.*;

public class TreeMap25CeilingEntry {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Ten");
        map.put(20, "Twenty");
        map.put(30, "Thirty");
        System.out.println("Entry with least key >= 25: " + map.ceilingEntry(25));
    }
}
