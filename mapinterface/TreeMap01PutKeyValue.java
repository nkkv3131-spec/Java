import java.util.*;

public class TreeMap01PutKeyValue {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(103, "Arun");
        map.put(101, "Ravi");
        map.put(102, "Priya");
        System.out.println(map);
    }
}
