import java.util.*;

public class LinkedList24Compare {
    public static void main(String[] args) {
        LinkedList<String> a = new LinkedList<>(Arrays.asList("Red", "Green"));
        LinkedList<String> b = new LinkedList<>(Arrays.asList("Red", "Green"));
        System.out.println(a.equals(b));
    }
}
