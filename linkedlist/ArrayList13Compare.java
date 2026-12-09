import java.util.*;

public class ArrayList13Compare {
    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<>(Arrays.asList("Red", "Green"));
        ArrayList<String> b = new ArrayList<>(Arrays.asList("Red", "Green"));
        System.out.println(a.equals(b));
    }
}
