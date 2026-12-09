import java.util.*;

public class LinkedList17Join {
    public static void main(String[] args) {
        LinkedList<String> a = new LinkedList<>(Arrays.asList("Red", "Green"));
        LinkedList<String> b = new LinkedList<>(Arrays.asList("Blue", "Yellow"));
        a.addAll(b);
        System.out.println(a);
    }
}
