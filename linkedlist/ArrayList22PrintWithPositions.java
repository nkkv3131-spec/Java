import java.util.*;

public class ArrayList22PrintWithPositions {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue"));
        for (int i = 0; i < colors.size(); i++) System.out.println(i + ": " + colors.get(i));
    }
}
