import java.util.*;

public class TreeSet09NumbersLessThanSeven {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>(Arrays.asList(2, 5, 7, 9, 12));
        System.out.println("Numbers less than 7: " + numbers.headSet(7));
    }
}
