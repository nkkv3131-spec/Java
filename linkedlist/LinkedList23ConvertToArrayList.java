import java.util.*;

public class LinkedList23ConvertToArrayList {
    public static void main(String[] args) {
        LinkedList<String> linked = new LinkedList<>(Arrays.asList("Red", "Green", "Blue"));
        ArrayList<String> array = new ArrayList<>(linked);
        System.out.println(array);
    }
}
