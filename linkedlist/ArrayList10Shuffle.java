import java.util.*;

public class ArrayList10Shuffle {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        Collections.shuffle(colors);
        System.out.println(colors);
    }
}
