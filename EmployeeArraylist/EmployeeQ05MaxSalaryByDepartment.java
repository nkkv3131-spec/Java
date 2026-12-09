import java.util.*;
import java.util.stream.Collectors;

public class EmployeeQ05MaxSalaryByDepartment {
    public static void main(String[] args) {
        Map<String, Optional<Employee>> result = EmployeeData.createEmployees().stream()
                .collect(Collectors.groupingBy(Employee::getDepName, TreeMap::new,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));

        result.forEach((department, employee) ->
                System.out.println(department + " : " + employee.get()));
    }
}
