class Employee {
    private int employee_id;
    private String employee_name;
    private double employee_salary;
    public Employee(int id, String name, double salary) {
        employee_id = id; employee_name = name; employee_salary = salary;
    }
    public int getEmployeeId() { return employee_id; }
    public void setEmployeeId(int id) { employee_id = id; }
    public String getEmployeeName() { return employee_name; }
    public void setEmployeeName(String name) { employee_name = name; }
    public String getEmployeeSalary() { return String.format("$%,.2f", employee_salary); }
}
public class Exercise04 {
    public static void main(String[] args) {
        Employee e = new Employee(101, "Anita Sharma", 62500.50);
        System.out.println(e.getEmployeeId() + " | " + e.getEmployeeName() + " | " + e.getEmployeeSalary());
        e.setEmployeeId(102); e.setEmployeeName("Priya Kumar");
        System.out.println(e.getEmployeeId() + " | " + e.getEmployeeName() + " | " + e.getEmployeeSalary());
    }
}
