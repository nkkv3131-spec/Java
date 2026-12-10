import java.util.*;

public class HashMap12ValuesCollection {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(101, "Ravi");
        map.put(102, "Priya");
        Collection<String> values = map.values();
        System.out.println("Values: " + values);
    }
}
