import java.util.*;

public class LinkedList02Iterate {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue"));
        for (String color : colors) System.out.println(color);
    }
}
