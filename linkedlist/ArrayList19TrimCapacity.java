import java.util.*;

public class ArrayList19TrimCapacity {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(100);
        colors.addAll(Arrays.asList("Red", "Green", "Blue"));
        colors.trimToSize();
        System.out.println("Size after trim: " + colors.size());
    }
}
