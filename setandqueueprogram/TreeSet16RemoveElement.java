import java.util.*;

public class TreeSet16RemoveElement {
    public static void main(String[] args) {
        TreeSet<String> colors = new TreeSet<>(Arrays.asList("Red", "Green", "Blue"));
        colors.remove("Green");
        System.out.println(colors);
    }
}
