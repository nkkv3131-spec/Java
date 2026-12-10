import java.util.*;

public class TreeSet06CloneTreeSet {
    public static void main(String[] args) {
        TreeSet<String> original = new TreeSet<>(Arrays.asList("Red", "Green", "Blue"));
        TreeSet<String> copy = (TreeSet<String>) original.clone();
        System.out.println("Original: " + original);
        System.out.println("Clone: " + copy);
    }
}
