import java.util.*;

public class HashMap08ContainsValue {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(101, "Ravi");
        map.put(102, "Priya");
        System.out.println("Contains value Priya? " + map.containsValue("Priya"));
    }
}
