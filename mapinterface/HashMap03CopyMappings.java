import java.util.*;

public class HashMap03CopyMappings {
    public static void main(String[] args) {
        Map<Integer, String> source = new HashMap<>();
        source.put(101, "Ravi");
        source.put(102, "Priya");
        Map<Integer, String> destination = new HashMap<>();
        destination.putAll(source);
        System.out.println("Copied map: " + destination);
    }
}
