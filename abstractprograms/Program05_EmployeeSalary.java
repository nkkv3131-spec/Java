abstract class Employee {
    protected String name;
    protected int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract double calculateSalary();
    abstract void displayInfo();
}

class Manager extends Employee {
    private final double monthlyBaseSalary;
    private final double bonus;

    Manager(String name, int id, double monthlyBaseSalary, double bonus) {
        super(name, id);
        this.monthlyBaseSalary = monthlyBaseSalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return monthlyBaseSalary + bonus;
    }

    @Override
    void displayInfo() {
        System.out.println("Role: Manager");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.printf("Monthly salary: $%.2f%n", calculateSalary());
    }
}

class Programmer extends Employee {
    private final double monthlyBaseSalary;
    private final double projectAllowance;

    Programmer(String name, int id, double monthlyBaseSalary, double projectAllowance) {
        super(name, id);
        this.monthlyBaseSalary = monthlyBaseSalary;
        this.projectAllowance = projectAllowance;
    }

    @Override
    double calculateSalary() {
        return monthlyBaseSalary + projectAllowance;
    }

    @Override
    void displayInfo() {
        System.out.println("Role: Programmer");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.printf("Monthly salary: $%.2f%n", calculateSalary());
    }
}

public class Program05_EmployeeSalary {
    public static void main(String[] args) {
        Employee manager = new Manager("Alice", 101, 6000, 1000);
        Employee programmer = new Programmer("Bob", 102, 5000, 500);

        manager.displayInfo();
        System.out.println();
        programmer.displayInfo();
    }
}
