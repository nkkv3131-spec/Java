import java.util.*;

public class LinkedList20RetrieveFirst {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println("First=" + colors.getFirst() + ", list=" + colors);
    }
}
