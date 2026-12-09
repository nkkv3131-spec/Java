public class Employee {
    private int empId;
    private String empName;
    private String gender;
    private String depName;
    private String status;
    private double salary;

    public Employee(int empId, String empName, String gender,
                    String depName, String status, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.gender = gender;
        this.depName = depName;
        this.status = status;
        this.salary = salary;
    }

    public int getEmpId() { return empId; }
    public String getEmpName() { return empName; }
    public String getGender() { return gender; }
    public String getDepName() { return depName; }
    public String getStatus() { return status; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return "Employee{empId=" + empId + ", empName='" + empName
                + "', gender='" + gender + "', depName='" + depName
                + "', status='" + status + "', salary=" + salary + "}";
    }
}
