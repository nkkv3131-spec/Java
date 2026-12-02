abstract class Employee {
    protected String name;
    protected String address;
    protected double salary;
    protected String jobTitle;

    Employee(String name, String address, double salary, String jobTitle) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }

    abstract double calculateBonus();

    void generatePerformanceReport() {
        System.out.println("Performance report");
        System.out.println("Name: " + name);
        System.out.println("Job title: " + jobTitle);
        System.out.println("Address: " + address);
        System.out.printf("Salary: %.2f%n", salary);
        System.out.printf("Bonus: %.2f%n", calculateBonus());
    }

    void manageProjects(String projectName) {
        System.out.println(name + " is working on project: " + projectName);
    }
}

class Manager extends Employee {
    Manager(String name, String address, double salary) {
        super(name, address, salary, "Manager");
    }

    @Override
    double calculateBonus() {
        return salary * 0.20;
    }

    @Override
    void manageProjects(String projectName) {
        System.out.println(name + " is planning and overseeing project: " + projectName);
    }
}

class Developer extends Employee {
    Developer(String name, String address, double salary) {
        super(name, address, salary, "Developer");
    }

    @Override
    double calculateBonus() {
        return salary * 0.12;
    }

    @Override
    void manageProjects(String projectName) {
        System.out.println(name + " is developing and testing project: " + projectName);
    }
}

class Programmer extends Employee {
    Programmer(String name, String address, double salary) {
        super(name, address, salary, "Programmer");
    }

    @Override
    double calculateBonus() {
        return salary * 0.10;
    }

    @Override
    void manageProjects(String projectName) {
        System.out.println(name + " is writing code for project: " + projectName);
    }
}

public class Program10_CompanyEmployees {
    public static void main(String[] args) {
        Employee[] employees = {
            new Manager("Ava", "12 Main Street", 80000),
            new Developer("Noah", "24 Oak Avenue", 65000),
            new Programmer("Mia", "36 Pine Road", 55000)
        };

        for (Employee employee : employees) {
            employee.generatePerformanceReport();
            employee.manageProjects("Website Upgrade");
            System.out.println();
        }
    }
}