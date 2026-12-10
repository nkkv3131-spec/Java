import java.util.*;

public class TreeMap09FirstAndLastKey {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(20, "Twenty");
        map.put(10, "Ten");
        map.put(30, "Thirty");
        System.out.println("First key: " + map.firstKey());
        System.out.println("Last key: " + map.lastKey());
    }
}
