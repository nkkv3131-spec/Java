import java.util.*;

public class LinkedList10FirstLastOccurrence {
    public static void main(String[] args) {
        LinkedList<String> colors = new LinkedList<>(Arrays.asList("Red", "Blue", "Green", "Blue"));
        System.out.println("First=" + colors.indexOf("Blue") + ", last=" + colors.lastIndexOf("Blue"));
    }
}
