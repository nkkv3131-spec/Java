import java.util.*;

public class TreeMap11FloorEntry {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Ten");
        map.put(20, "Twenty");
        map.put(30, "Thirty");
        System.out.println("Entry with greatest key <= 25: " + map.floorEntry(25));
    }
}
