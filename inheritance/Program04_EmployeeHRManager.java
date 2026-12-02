class Employee {
    void work() {
        System.out.println("Employee is working.");
    }

    double getSalary() {
        return 50000.0;
    }
}

class HRManager extends Employee {
    @Override
    void work() {
        System.out.println("HR Manager is managing human resources.");
    }

    void addEmployee(String name) {
        System.out.println(name + " has been added as an employee.");
    }
}

public class Program04_EmployeeHRManager {
    public static void main(String[] args) {
        HRManager manager = new HRManager();

        manager.work();
        System.out.println("Salary: " + manager.getSalary());
        manager.addEmployee("Alex");
    }
}