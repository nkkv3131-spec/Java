import java.util.*;

public class ArrayList03InsertFirst {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Green", "Blue"));
        colors.add(0, "Red");
        System.out.println(colors);
    }
}
