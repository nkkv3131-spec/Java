import java.util.*;

public class TreeSet08CompareTwoSets {
    public static void main(String[] args) {
        TreeSet<Integer> first = new TreeSet<>(Arrays.asList(10, 20, 30));
        TreeSet<Integer> second = new TreeSet<>(Arrays.asList(10, 20, 30));
        System.out.println("TreeSets are equal: " + first.equals(second));
    }
}
