

abstract class Employee {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Abstract method
    abstract void calculateSalary();
}

// Subclass Manager
class Manager extends Employee {
    double baseSalary;
    double bonus;

    Manager(String name, int id, double baseSalary, double bonus) {
        super(name, id);
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    @Override
    void calculateSalary() {
        double totalSalary = baseSalary + bonus;
        System.out.println("Manager " + name + "'s Salary: " + totalSalary);
    }
}

// Subclass Developer
class Developer extends Employee {
    double hourlyRate;
    int hoursWorked;

    Developer(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    void calculateSalary() {
        double totalSalary = hourlyRate * hoursWorked;
        System.out.println("Developer " + name + "'s Salary: " + totalSalary);
    }
}

// Subclass Intern
class Intern extends Employee {
    double stipend;

    Intern(String name, int id, double stipend) {
        super(name, id);
        this.stipend = stipend;
    }

    @Override
    void calculateSalary() {
        System.out.println("Intern " + name + "'s Salary: " + stipend);
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        // Using polymorphism
        Employee e1 = new Manager("Alice", 101, 50000, 10000);
        Employee e2 = new Developer("Bob", 102, 1000, 45);
        Employee e3 = new Intern("Charlie", 103, 8000);

        // Dynamic method invocation
        e1.calculateSalary();
        e2.calculateSalary();
        e3.calculateSalary();
    }
}
