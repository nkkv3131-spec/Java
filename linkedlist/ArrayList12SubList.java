import java.util.*;

public class ArrayList12SubList {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow", "Black"));
        System.out.println(colors.subList(1, 4));
    }
}
