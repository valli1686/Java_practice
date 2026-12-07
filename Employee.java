import java.util.*;
import java.util.stream.Collectors;

class Employee {

    private String name;
    private String department;
    private double salary;

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " - " + department + " - " + salary;
    }
}

public class EmployeeSalaryAnalysis {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Ravi", "IT", 55000));
        employees.add(new Employee("Priya", "HR", 45000));
        employees.add(new Employee("Anu", "IT", 75000));
        employees.add(new Employee("Kiran", "Finance", 60000));
        employees.add(new Employee("Rahul", "IT", 40000));

        // Filter employees earning above 50000
        System.out.println("Employees earning above 50000:");

        employees.stream()
                 .filter(e -> e.getSalary() > 50000)
                 .forEach(System.out::println);

        // Sort employees by salary in descending order
        System.out.println("\nSalary in descending order:");

        employees.stream()
                 .sorted(Comparator.comparingDouble(
                         Employee::getSalary).reversed())
                 .forEach(System.out::println);

        // Find highest-paid employee
        Optional<Employee> highest = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary));

        highest.ifPresent(e ->
                System.out.println("\nHighest paid: " + e.getName()));

        // Calculate average salary
        double average = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);

        System.out.println("Average salary: " + average);

        // Group employees by department
        Map<String, List<Employee>> departments = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        System.out.println("\nDepartment-wise employees:");

        departments.forEach((dept, list) ->
                System.out.println(dept + " : " + list));

        // Count employees in each department
        Map<String, Long> count = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.counting()));

        System.out.println("\nDepartment count: " + count);
    }
}