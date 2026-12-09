import java.util.*;
import java.util.stream.Collectors;

public class EmployeeQ12AverageSalaryByDepartment {
    public static void main(String[] args) {
        Map<String, Double> averages = EmployeeData.createEmployees().stream()
                .collect(Collectors.groupingBy(Employee::getDepName, TreeMap::new,
                        Collectors.averagingDouble(Employee::getSalary)));
        averages.forEach((department, average) ->
                System.out.printf("%s average salary: %.2f%n", department, average));
    }
}
