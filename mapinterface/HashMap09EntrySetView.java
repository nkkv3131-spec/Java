import java.util.*;

public class HashMap09EntrySetView {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(101, "Ravi");
        map.put(102, "Priya");
        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        System.out.println("Map entries: " + entries);
    }
}
