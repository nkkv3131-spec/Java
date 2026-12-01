import java.time.LocalDate;
import java.time.Period;

class Employee {
    private String name;
    private double salary;
    private LocalDate hireDate;

    public Employee(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    public int yearsOfService() {
        return Period.between(hireDate, LocalDate.now()).getYears();
    }

    public void display() {
        System.out.println(name + " | Salary: " + salary + " | Years of service: " + yearsOfService());
    }
}

public class Exercise09 {
    public static void main(String[] args) {
        Employee employee = new Employee("Meera", 52000, LocalDate.of(2018, 6, 15));
        employee.display();
    }
}
