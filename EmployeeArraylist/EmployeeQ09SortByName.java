import java.util.*;

public class EmployeeQ09SortByName {
    public static void main(String[] args) {
        List<Employee> employees = EmployeeData.createEmployees();
        employees.sort(Comparator.comparing(Employee::getEmpName,
                String.CASE_INSENSITIVE_ORDER));
        employees.forEach(System.out::println);
    }
}
