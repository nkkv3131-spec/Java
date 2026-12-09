import java.util.*;
import java.util.stream.Collectors;

public class EmployeeQ02CountByDepartment {
    public static void main(String[] args) {
        Map<String, Long> counts = EmployeeData.createEmployees().stream()
                .collect(Collectors.groupingBy(Employee::getDepName, TreeMap::new, Collectors.counting()));
        counts.forEach((department, count) ->
                System.out.println(department + " : " + count + " employees"));
    }
}
