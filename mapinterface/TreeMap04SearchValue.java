import java.util.*;

public class TreeMap04SearchValue {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(101, "Ravi");
        map.put(102, "Priya");
        System.out.println("Value Priya exists? " + map.containsValue("Priya"));
    }
}
