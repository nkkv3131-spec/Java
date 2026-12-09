import java.util.ArrayList;
import java.util.List;

public class EmployeeData {
    public static List<Employee> createEmployees() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Lohith", "Male", "CSE", "active", 20000));
        employees.add(new Employee(102, "Sankar", "Male", "EEE", "inactive", 25000));
        employees.add(new Employee(103, "Sankar1", "Male", "EEE", "inactive", 25000));
        employees.add(new Employee(104, "Priya", "Female", "CSE", "active", 30000));
        employees.add(new Employee(105, "Anu", "Female", "ECE", "active", 28000));
        employees.add(new Employee(106, "Rahul", "Male", "ECE", "inactive", 22000));
        employees.add(new Employee(107, "Divya", "Female", "CSE", "inactive", 35000));
        return employees;
    }
}
