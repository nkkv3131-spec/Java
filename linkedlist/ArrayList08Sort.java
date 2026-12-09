import java.util.*;

public class ArrayList08Sort {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Yellow", "Blue", "Red", "Green"));
        Collections.sort(colors);
        System.out.println(colors);
    }
}
