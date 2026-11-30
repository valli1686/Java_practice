
abstract class Employee {
    private final int id;
    private String name;
    private double salary;

    static String company = "Google";
    private static int nextId;
    private static int count;

    // Static block
    static {
        nextId = 101;
        count = 0;
        System.out.println("Employee system initialized");
    }

    // Instance block
    {
        id = nextId++;
        count++;
    }

    // No-argument constructor
    Employee() {
        this("Unknown", 0);
    }

    // Parameterized constructor
    Employee(String name, double salary) {
        this.name = name;
        setSalary(salary);
    }

    // Copy constructor
    Employee(Employee e) {
        this(e.name, e.salary);
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    // Setter with validation and method chaining
    public Employee setName(String name) {
        this.name = name;
        return this;
    }

    public Employee setSalary(double salary) {
        if (salary >= 0)
            this.salary = salary;
        return this;
    }

    // Static method
    public static int getCount() {
        return count;
    }

    // Abstract method
    abstract double calculateBonus();

    // Method overloading
    double calculateBonus(double percentage) {
        return salary * percentage / 100;
    }

    double calculateBonus(double percentage, double extra) {
        return salary * percentage / 100 + extra;
    }

    // Protected method
    protected void work() {
        System.out.println("Employee working");
    }

    // Final method
    public final void displayId() {
        System.out.println("Employee ID: " + id);
    }

    // Concrete method
    public void display() {
        double bonus = calculateBonus();

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Company: " + company);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + bonus);
    }
}

// Single inheritance
class Developer extends Employee {

    Developer() {
        super();
    }

    Developer(String name, double salary) {
        super(name, salary);
    }

    Developer(Developer d) {
        super(d);
    }

    @Override
    double calculateBonus() {
        return getSalary() * 0.20;
    }

    @Override
    protected void work() {
        super.work();
        System.out.println("Developing software");
    }

    void code() {
        System.out.println("Writing Java code");
    }
}

// Multilevel inheritance and final class
final class SeniorDeveloper extends Developer {

    SeniorDeveloper(String name, double salary) {
        super(name, salary);
    }

    @Override
    double calculateBonus() {
        return getSalary() * 0.30;
    }
}

// Hierarchical inheritance
class Tester extends Employee {

    Tester(String name, double salary) {
        super(name, salary);
    }

    @Override
    double calculateBonus() {
        return getSalary() * 0.10;
    }

    @Override
    protected void work() {
        System.out.println("Testing software");
    }
}

public class EmployeeManagement {

    // Passing and returning objects
    static Employee highestSalary(Employee a, Employee b) {
        return a.getSalary() > b.getSalary() ? a : b;
    }

    public static void main(String[] args) {

        // Upcasting
        Employee e1 = new Developer("Ravi", 50000);
        Employee e2 = new Tester("Priya", 40000);
        Employee e3 = new SeniorDeveloper("Arjun", 80000);

        // No-argument constructor
        Developer d1 = new Developer();

        // Method chaining
        d1.setName("Anjali").setSalary(45000);

        // Copy constructor
        Developer d2 = new Developer(d1);

        Employee[] employees = {e1, e2, e3, d1, d2};

        // Runtime polymorphism
        for (Employee e : employees) {
            e.display();
            e.work();
            System.out.println("----------------");
        }

        // Compile-time polymorphism
        System.out.println("Custom bonus: "
                + e1.calculateBonus(15));

        System.out.println("Bonus with extra: "
                + e1.calculateBonus(15, 2000));

        Employee highest = highestSalary(e1, e3);

        System.out.println("Highest salary: "
                + highest.getName());

        System.out.println("Total employees: "
                + Employee.getCount());
    }
}
