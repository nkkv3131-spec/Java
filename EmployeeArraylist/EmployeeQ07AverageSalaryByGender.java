import java.util.*;
import java.util.stream.Collectors;

public class EmployeeQ07AverageSalaryByGender {
    public static void main(String[] args) {
        Map<String, Double> averages = EmployeeData.createEmployees().stream()
                .collect(Collectors.groupingBy(e -> e.getGender().toLowerCase(),
                        TreeMap::new, Collectors.averagingDouble(Employee::getSalary)));
        averages.forEach((gender, average) ->
                System.out.printf("%s average salary: %.2f%n", gender, average));
    }
}
