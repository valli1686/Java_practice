import java.io.*;
import java.nio.file.*;
import java.util.*;

public class StudentFileManagement {

    private static final Path FILE = Paths.get("students.txt");

    // CREATE
    public static void addStudent(String name) throws IOException {

        Files.write(FILE,
                Collections.singletonList(name),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);

        System.out.println("Student added successfully.");
    }

    // READ
    public static List<String> readStudents() throws IOException {

        if (!Files.exists(FILE)) {
            return new ArrayList<>();
        }

        return new ArrayList<>(Files.readAllLines(FILE));
    }

    // DISPLAY
    public static void displayStudents() throws IOException {

        List<String> students = readStudents();

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        students.forEach(System.out::println);
    }

    // UPDATE
    public static void updateStudent(String oldName, String newName)
            throws IOException {

        List<String> students = readStudents();

        int index = students.indexOf(oldName);

        if (index != -1) {
            students.set(index, newName);
            Files.write(FILE, students);
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    // DELETE
    public static void deleteStudent(String name) throws IOException {

        List<String> students = readStudents();

        if (students.remove(name)) {
            Files.write(FILE, students);
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    // SEARCH
    public static void searchStudent(String name) throws IOException {

        boolean found = readStudents().stream()
                .anyMatch(s -> s.equalsIgnoreCase(name));

        System.out.println(found ? "Student found" : "Student not found");
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            while (true) {

                System.out.println("\n1. Add Student");
                System.out.println("2. Display Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Search Student");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");

                try {

                    int choice = Integer.parseInt(sc.nextLine());

                    switch (choice) {

                        case 1:
                            System.out.print("Enter name: ");
                            addStudent(sc.nextLine());
                            break;

                        case 2:
                            displayStudents();
                            break;

                        case 3:
                            System.out.print("Enter old name: ");
                            String oldName = sc.nextLine();

                            System.out.print("Enter new name: ");
                            String newName = sc.nextLine();

                            updateStudent(oldName, newName);
                            break;

                        case 4:
                            System.out.print("Enter name: ");
                            deleteStudent(sc.nextLine());
                            break;

                        case 5:
                            System.out.print("Enter name: ");
                            searchStudent(sc.nextLine());
                            break;

                        case 6:
                            System.out.println("Program terminated.");
                            return;

                        default:
                            System.out.println("Invalid choice.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Enter a valid number.");

                } catch (IOException e) {
                    System.out.println("File error: " + e.getMessage());
                }
            }
        }
    }
}