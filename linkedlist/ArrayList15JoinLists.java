import java.util.*;

public class ArrayList15JoinLists {
    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<>(Arrays.asList("Red", "Green"));
        ArrayList<String> b = new ArrayList<>(Arrays.asList("Blue", "Yellow"));
        a.addAll(b);
        System.out.println(a);
    }
}
