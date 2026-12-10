import java.util.*;

public class TreeMap15HigherKey {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Ten");
        map.put(20, "Twenty");
        map.put(30, "Thirty");
        System.out.println("Least key strictly greater than 20: " + map.higherKey(20));
    }
}
