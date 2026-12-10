import java.util.*;

public class TreeSet11FloorElement {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>(Arrays.asList(10, 20, 30, 40));
        System.out.println("Floor of 25: " + numbers.floor(25));
    }
}
