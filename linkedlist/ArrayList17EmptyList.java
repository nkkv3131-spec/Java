import java.util.*;

public class ArrayList17EmptyList {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green"));
        colors.clear();
        System.out.println(colors);
    }
}
