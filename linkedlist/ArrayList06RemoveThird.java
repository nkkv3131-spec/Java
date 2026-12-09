import java.util.*;

public class ArrayList06RemoveThird {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.remove(2);
        System.out.println(colors);
    }
}
