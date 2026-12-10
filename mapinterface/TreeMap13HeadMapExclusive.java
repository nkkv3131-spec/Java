import java.util.*;

public class TreeMap13HeadMapExclusive {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        for (int key : new int[]{10, 20, 30, 40, 50}) map.put(key, "Value" + key);
        System.out.println("Keys strictly less than 30: " + map.headMap(30));
    }
}
