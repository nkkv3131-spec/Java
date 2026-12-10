import java.util.*;

public class TreeMap16LowerEntry {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Ten");
        map.put(20, "Twenty");
        map.put(30, "Thirty");
        System.out.println("Entry with greatest key < 25: " + map.lowerEntry(25));
    }
}
