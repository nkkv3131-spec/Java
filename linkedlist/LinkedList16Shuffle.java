import java.util.*;

public class LinkedList16Shuffle {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        Collections.shuffle(colors);
        System.out.println(colors);
    }
}
