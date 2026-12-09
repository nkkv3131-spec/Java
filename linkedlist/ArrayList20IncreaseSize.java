import java.util.*;

public class ArrayList20IncreaseSize {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>();
        colors.ensureCapacity(10);
        colors.addAll(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        System.out.println(colors + " size=" + colors.size());
    }
}
