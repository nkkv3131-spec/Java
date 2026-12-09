import java.util.*;
import java.util.stream.Collectors;

public class EmployeeQ03ActiveInactive {
    public static void main(String[] args) {
        Map<String, List<Employee>> byStatus = EmployeeData.createEmployees().stream()
                .collect(Collectors.groupingBy(e -> e.getStatus().toLowerCase(),
                        TreeMap::new, Collectors.toList()));

        byStatus.forEach((status, employees) -> {
            System.out.println("\n" + status.toUpperCase() + " employees:");
            employees.forEach(System.out::println);
        });
    }
}
