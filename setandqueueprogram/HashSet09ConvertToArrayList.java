import java.util.*;

public class HashSet09ConvertToArrayList {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        ArrayList<String> list = new ArrayList<>(set);
        System.out.println(list);
    }
}
