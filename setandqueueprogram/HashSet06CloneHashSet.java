import java.util.*;

public class HashSet06CloneHashSet {
    public static void main(String[] args) {
        HashSet<String> original = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        HashSet<String> copy = (HashSet<String>) original.clone();
        System.out.println("Original: " + original);
        System.out.println("Clone: " + copy);
    }
}
