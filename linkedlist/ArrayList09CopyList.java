import java.util.*;

public class ArrayList09CopyList {
    public static void main(String[] args) {
        ArrayList<String> source = new ArrayList<>(Arrays.asList("Red", "Green", "Blue"));
        ArrayList<String> copy = new ArrayList<>(source);
        System.out.println(copy);
    }
}
