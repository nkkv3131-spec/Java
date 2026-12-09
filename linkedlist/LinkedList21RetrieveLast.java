import java.util.*;

public class LinkedList21RetrieveLast {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println("Last=" + colors.getLast() + ", list=" + colors);
    }
}
