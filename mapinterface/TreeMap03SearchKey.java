import java.util.*;

public class TreeMap03SearchKey {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(101, "Ravi");
        map.put(102, "Priya");
        System.out.println("Key 102 exists? " + map.containsKey(102));
    }
}
