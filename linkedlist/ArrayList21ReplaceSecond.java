import java.util.*;

public class ArrayList21ReplaceSecond {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue"));
        colors.set(1, "Orange");
        System.out.println(colors);
    }
}
