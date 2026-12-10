import java.util.*;

public class HashSet07ConvertToArray {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        Object[] array = set.toArray();
        System.out.println(Arrays.toString(array));
    }
}
