import java.util.*;

public class LinkedList12RemoveSpecified {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Green", "Blue"));
        colors.remove("Green");
        System.out.println(colors);
    }
}
