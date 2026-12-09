import java.util.*;

public class LinkedList11DisplayPositions {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue"));
        for (int i = 0; i < colors.size(); i++) System.out.println(i + ": " + colors.get(i));
    }
}
