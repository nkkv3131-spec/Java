import java.util.*;

public class EmployeeQ04MaxMinSalary {
    public static void main(String[] args) {
        List<Employee> employees = EmployeeData.createEmployees();

        Employee max = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary)).orElseThrow();
        Employee min = employees.stream()
                .min(Comparator.comparingDouble(Employee::getSalary)).orElseThrow();

        System.out.println("Maximum salary employee: " + max);
        System.out.println("Minimum salary employee: " + min);
    }
}
