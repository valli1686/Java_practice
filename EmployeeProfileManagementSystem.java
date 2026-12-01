import java.util.HashSet;

class Address {

    private String city;

    Address(String city) {
        this.city = city;
    }

    // Copy constructor
    Address(Address address) {
        this.city = address.city;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}

interface WorkStatus {

    default void showStatus() {
        System.out.println("Work status: Active");
    }
}

interface AccountStatus {

    default void showStatus() {
        System.out.println("Account status: Verified");
    }
}

final class Employee implements WorkStatus, AccountStatus {

    private final int id;
    private String name;
    private Address address;

    Employee(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    // Deep copy constructor
    Employee(Employee employee) {
        this.id = employee.id;
        this.name = employee.name;
        this.address = new Address(employee.address);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }

    public Employee shallowCopy() {
        return new Employee(id, name, address);
    }

    public Employee deepCopy() {
        return new Employee(this);
    }

    // Resolving diamond problem
    @Override
    public void showStatus() {
        WorkStatus.super.showStatus();
        AccountStatus.super.showStatus();
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + address.getCity();
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Employee))
            return false;

        Employee employee = (Employee) obj;

        return this.id == employee.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    // Static nested class
    static class CompanyPolicy {

        static void display() {
            System.out.println("Company Policy: Data Protection");
        }
    }

    // Member inner class
    class IdentityCard {

        void display() {
            System.out.println("ID Card: " + id + " - " + name);
        }
    }

    void generateReport() {

        String reportType = "Employee Report";

        // Local inner class
        class Report {

            void print() {
                System.out.println(reportType + ": " + name);
            }
        }

        Report report = new Report();
        report.print();
    }
}

// Immutable class with a mutable nested object
final class EmployeeSnapshot {

    private final int id;
    private final String name;
    private final Address address;

    EmployeeSnapshot(Employee employee) {
        this.id = employee.getId();
        this.name = employee.getName();

        // Defensive copying during initialization
        this.address = new Address(employee.getAddress());
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {

        // Defensive copying during retrieval
        return new Address(address);
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + address.getCity();
    }
}

interface Notification {
    void send(String message);
}

public class EmployeeProfileManagementSystem {

    public static void main(String[] args) {

        Employee original = new Employee(
                101, "Ravi", new Address("Hyderabad"));

        Employee shallow = original.shallowCopy();
        Employee deep = original.deepCopy();

        EmployeeSnapshot snapshot =
                new EmployeeSnapshot(original);

        // Modifying shared address
        shallow.getAddress().setCity("Mumbai");

        // Modifying independent address
        deep.getAddress().setCity("Chennai");

        // Attempting to modify immutable snapshot
        snapshot.getAddress().setCity("Delhi");

        System.out.println("Original: " + original);
        System.out.println("Shallow: " + shallow);
        System.out.println("Deep: " + deep);
        System.out.println("Snapshot: " + snapshot);

        // Reference identity vs logical equality
        System.out.println("\nSame reference: "
                + (original == deep));

        System.out.println("Logically equal: "
                + original.equals(deep));

        // Demonstrating equals and hashCode contract
        HashSet<Employee> employees = new HashSet<>();

        employees.add(original);
        employees.add(shallow);
        employees.add(deep);

        System.out.println("Unique employees: "
                + employees.size());

        // Resolving diamond problem
        System.out.println();
        original.showStatus();

        // Static nested class
        Employee.CompanyPolicy.display();

        // Member inner class
        Employee.IdentityCard card =
                original.new IdentityCard();

        card.display();

        // Local inner class
        original.generateReport();

        // Anonymous inner class
        Notification notification = new Notification() {

            @Override
            public void send(String message) {
                System.out.println("Email: " + message);
            }
        };

        notification.send("Employee profile processed");
    }
}