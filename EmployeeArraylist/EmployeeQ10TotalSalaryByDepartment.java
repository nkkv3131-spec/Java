import java.util.*;
import java.util.stream.Collectors;

public class EmployeeQ10TotalSalaryByDepartment {
    public static void main(String[] args) {
        Map<String, Double> totals = EmployeeData.createEmployees().stream()
                .collect(Collectors.groupingBy(Employee::getDepName, TreeMap::new,
                        Collectors.summingDouble(Employee::getSalary)));
        totals.forEach((department, total) ->
                System.out.printf("%s total salary: %.2f%n", department, total));
    }
}
