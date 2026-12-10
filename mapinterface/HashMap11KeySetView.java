import java.util.*;

public class HashMap11KeySetView {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(101, "Ravi");
        map.put(102, "Priya");
        Set<Integer> keys = map.keySet();
        System.out.println("Keys: " + keys);
    }
}
