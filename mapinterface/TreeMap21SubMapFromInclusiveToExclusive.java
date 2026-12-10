import java.util.*;

public class TreeMap21SubMapFromInclusiveToExclusive {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        for (int key : new int[]{10, 20, 30, 40, 50}) map.put(key, "Value" + key);
        System.out.println("Range [20, 40): " + map.subMap(20, true, 40, false));
    }
}
