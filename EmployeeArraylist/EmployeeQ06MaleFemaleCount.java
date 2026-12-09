import java.util.*;
import java.util.stream.Collectors;

public class EmployeeQ06MaleFemaleCount {
    public static void main(String[] args) {
        Map<String, Long> counts = EmployeeData.createEmployees().stream()
                .collect(Collectors.groupingBy(e -> e.getGender().toLowerCase(),
                        TreeMap::new, Collectors.counting()));
        counts.forEach((gender, count) ->
                System.out.println(gender + " employees: " + count));
    }
}
