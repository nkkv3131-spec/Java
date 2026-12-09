import java.util.*;

public class ArrayList11Reverse {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue"));
        Collections.reverse(colors);
        System.out.println(colors);
    }
}
