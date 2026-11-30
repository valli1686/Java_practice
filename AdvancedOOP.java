
class Address {

    String city;

    Address(String city) {
        this.city = city;
    }
}

class Student {

    private final int id;
    private String name;
    Address address;

    Student(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    // Shallow copy constructor
    Student(Student s) {
        this.id = s.id;
        this.name = s.name;
        this.address = s.address;
    }

    // Deep copy
    Student deepCopy() {
        return new Student(
                id,
                name,
                new Address(address.city)
        );
    }

    @Override
    public String toString() {
        return id + " " + name + " " + address.city;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Student))
            return false;

        Student s = (Student) obj;
        return this.id == s.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}

// Immutable class with defensive copying
final class StudentCard {

    private final int id;
    private final String name;
    private final Address address;

    StudentCard(int id, String name, Address address) {
        this.id = id;
        this.name = name;

        // Defensive copy during initialization
        this.address = new Address(address.city);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        // Defensive copy while returning
        return new Address(address.city);
    }
}

class University {

    static String universityName = "Aditya University";
    private String department = "CSE";

    // Static nested class
    static class Information {

        void display() {
            System.out.println(universityName);
        }
    }

    // Member inner class
    class Department {

        void display() {
            System.out.println("Department: " + department);
        }
    }

    void showDetails() {

        String location = "Surampalem";

        // Local inner class
        class Location {

            void display() {
                System.out.println("Location: " + location);
            }
        }

        Location l = new Location();
        l.display();
    }
}

interface Notification {
    void send();
}

public class AdvancedOOP {

    public static void main(String[] args) {

        Address address = new Address("Hyderabad");

        Student s1 = new Student(101, "Ravi", address);

        // Reference copying
        Student reference = s1;

        // Shallow copying
        Student shallow = new Student(s1);

        // Deep copying
        Student deep = s1.deepCopy();

        shallow.address.city = "Mumbai";

        System.out.println("Original: " + s1);
        System.out.println("Reference: " + reference);
        System.out.println("Shallow: " + shallow);
        System.out.println("Deep: " + deep);

        // Reference comparison
        System.out.println("Reference equality: "
                + (s1 == shallow));

        // Logical comparison
        System.out.println("Logical equality: "
                + s1.equals(shallow));

        System.out.println("Hash code: " + s1.hashCode());

        // Immutable object
        StudentCard card =
                new StudentCard(101, "Ravi", address);

        address.city = "Delhi";

        Address copiedAddress = card.getAddress();
        copiedAddress.city = "Chennai";

        System.out.println("Immutable card: "
                + card.getName() + " "
                + card.getAddress().city);

        // Static nested class
        University.Information info =
                new University.Information();

        info.display();

        // Member inner class
        University university = new University();

        University.Department dept =
                university.new Department();

        dept.display();

        // Local inner class
        university.showDetails();

        // Anonymous inner class
        Notification notification = new Notification() {

            @Override
            public void send() {
                System.out.println("Student registration successful");
            }
        };

        notification.send();
    }
}
