import java.util.*;

public class ArrayList07SearchElement {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue"));
        System.out.println("Found: " + colors.contains("Green"));
    }
}
