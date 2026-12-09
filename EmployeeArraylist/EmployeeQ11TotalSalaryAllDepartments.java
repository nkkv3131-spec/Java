import java.util.*;

public class EmployeeQ11TotalSalaryAllDepartments {
    public static void main(String[] args) {
        double total = EmployeeData.createEmployees().stream()
                .mapToDouble(Employee::getSalary).sum();
        System.out.printf("Total salary of all departments: %.2f%n", total);
    }
}
