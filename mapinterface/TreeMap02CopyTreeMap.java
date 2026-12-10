import java.util.*;

public class TreeMap02CopyTreeMap {
    public static void main(String[] args) {
        TreeMap<Integer, String> original = new TreeMap<>();
        original.put(103, "Arun");
        original.put(101, "Ravi");
        original.put(102, "Priya");
        TreeMap<Integer, String> copy = new TreeMap<>(original);
        System.out.println("Original: " + original);
        System.out.println("Copy: " + copy);
    }
}
