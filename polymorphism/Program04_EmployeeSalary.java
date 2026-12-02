class Employee {
    double calculateSalary() {
        return 0.0;
    }
}

class Manager extends Employee {
    private final double basicSalary;
    private final double allowance;

    Manager(double basicSalary, double allowance) {
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return basicSalary + allowance;
    }
}

class Programmer extends Employee {
    private final double monthlySalary;
    private final double bonus;

    Programmer(double monthlySalary, double bonus) {
        this.monthlySalary = monthlySalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return monthlySalary + bonus;
    }
}

public class Program04_EmployeeSalary {
    public static void main(String[] args) {
        Employee manager = new Manager(60000, 10000);
        Employee programmer = new Programmer(50000, 5000);

        System.out.printf("Manager salary: %.2f%n", manager.calculateSalary());
        System.out.printf("Programmer salary: %.2f%n", programmer.calculateSalary());
    }
}