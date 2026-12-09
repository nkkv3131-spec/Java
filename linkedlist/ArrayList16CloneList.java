import java.util.*;

public class ArrayList16CloneList {
    public static void main(String[] args) {
        ArrayList<String> original = new ArrayList<>(Arrays.asList("Red", "Green", "Blue"));
        @SuppressWarnings("unchecked")
        ArrayList<String> copy = (ArrayList<String>) original.clone();
        System.out.println(copy);
    }
}
