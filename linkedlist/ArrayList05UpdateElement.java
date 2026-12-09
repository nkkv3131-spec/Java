import java.util.*;

public class ArrayList05UpdateElement {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue"));
        colors.set(1, "Yellow");
        System.out.println(colors);
    }
}
