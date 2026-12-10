import java.util.*;

public class TreeMap06DeleteAllElements {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(101, "Ravi");
        map.put(102, "Priya");
        map.clear();
        System.out.println(map);
    }
}
