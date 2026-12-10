import java.util.*;

public class HashMap02CountMappings {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(101, "Ravi");
        map.put(102, "Priya");
        map.put(103, "Arun");
        System.out.println("Number of mappings: " + map.size());
    }
}
