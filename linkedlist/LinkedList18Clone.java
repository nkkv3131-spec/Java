import java.util.*;

public class LinkedList18Clone {
    public static void main(String[] args) {
        LinkedList<String> original = new LinkedList<>(Arrays.asList("Red", "Green", "Blue"));
        @SuppressWarnings("unchecked")
        LinkedList<String> copy = (LinkedList<String>) original.clone();
        System.out.println(copy);
    }
}
