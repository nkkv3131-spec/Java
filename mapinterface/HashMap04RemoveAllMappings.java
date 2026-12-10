import java.util.*;

public class HashMap04RemoveAllMappings {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(101, "Ravi");
        map.put(102, "Priya");
        map.clear();
        System.out.println(map);
    }
}
