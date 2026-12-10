import java.util.*;

public class HashMap06ShallowCopy {
    public static void main(String[] args) {
        HashMap<Integer, String> original = new HashMap<>();
        original.put(101, "Ravi");
        original.put(102, "Priya");
        HashMap<Integer, String> copy = (HashMap<Integer, String>) original.clone();
        System.out.println("Original: " + original);
        System.out.println("Shallow copy: " + copy);
    }
}
