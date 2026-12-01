class Employee {
    private String name;
    private String jobTitle;
    private double salary;

    public Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    public void updateSalary(double newSalary) {
        if (newSalary >= 0) salary = newSalary;
    }

    public void increaseSalary(double percentage) {
        if (percentage >= 0) salary += salary * percentage / 100.0;
    }

    public void display() {
        System.out.println(name + " | " + jobTitle + " | Salary: " + salary);
    }
}

public class Exercise06 {
    public static void main(String[] args) {
        Employee employee = new Employee("Anita", "Developer", 45000);
        employee.display();
        employee.increaseSalary(10);
        employee.display();
        employee.updateSalary(60000);
        employee.display();
    }
}
