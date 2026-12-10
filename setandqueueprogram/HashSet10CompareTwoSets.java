import java.util.*;

public class HashSet10CompareTwoSets {
    public static void main(String[] args) {
        Set<String> first = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        Set<String> second = new HashSet<>(Arrays.asList("Blue", "Green", "Red"));
        System.out.println("Sets are equal: " + first.equals(second));
    }
}
