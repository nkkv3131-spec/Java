import java.util.*;
import java.util.stream.Collectors;

public class EmployeeQ01DetailsByDepartment {
    public static void main(String[] args) {
        Map<String, List<Employee>> byDepartment = EmployeeData.createEmployees().stream()
                .collect(Collectors.groupingBy(Employee::getDepName, TreeMap::new, Collectors.toList()));

        byDepartment.forEach((department, employees) -> {
            System.out.println("\nDepartment: " + department);
            employees.forEach(System.out::println);
        });
    }
}
