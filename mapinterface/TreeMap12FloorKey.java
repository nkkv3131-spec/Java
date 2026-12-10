import java.util.*;

public class TreeMap12FloorKey {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Ten");
        map.put(20, "Twenty");
        map.put(30, "Thirty");
        System.out.println("Greatest key <= 25: " + map.floorKey(25));
    }
}
