package studentmanagement;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // The file is created automatically in IntelliJ's working directory.
        StudentManager manager;
        try {
            manager = new StudentManager(Paths.get("students.txt"));
        } catch (IOException e) {
            System.out.println("Cannot safely load student records: " + e.getMessage());
            System.out.println("Fix or back up students.txt before restarting. No data was overwritten.");
            return;
        }
        System.out.println("Loaded " + manager.count() + " saved student(s).");
        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            int choice = readInt("Enter your choice (1-6): ", 1, 6);
            try {
                switch (choice) {
                    case 1: {
                        int id = readInt("Student ID: ", 1, Integer.MAX_VALUE);
                        if (manager.searchStudent(id) != null) {
                            System.out.println("This student ID already exists.");
                            break;
                        }
                        String name = readText("Student name: ");
                        int age = readInt("Student age (5-100): ", 5, 100);
                        String course = readText("Course name: ");
                        manager.addStudent(new Student(id, name, age, course));
                        System.out.println("Student added and saved.");
                        break;
                    }
                    case 2:
                        if (manager.count() == 0) System.out.println("No students found.");
                        else for (Student s : manager.getAllStudents()) System.out.println(s);
                        break;
                    case 3: {
                        int id = readInt("ID to search: ", 1, Integer.MAX_VALUE);
                        Student s = manager.searchStudent(id);
                        System.out.println(s == null ? "Student not found." : s);
                        break;
                    }
                    case 4: {
                        int id = readInt("ID to update: ", 1, Integer.MAX_VALUE);
                        if (manager.searchStudent(id) == null) {
                            System.out.println("Student not found.");
                            break;
                        }
                        String name = readText("New name: ");
                        int age = readInt("New age (5-100): ", 5, 100);
                        String course = readText("New course: ");
                        manager.updateStudent(id, name, age, course);
                        System.out.println("Student updated and saved.");
                        break;
                    }
                    case 5: {
                        int id = readInt("ID to delete: ", 1, Integer.MAX_VALUE);
                        Student s = manager.searchStudent(id);
                        if (s == null) {
                            System.out.println("Student not found.");
                        } else {
                            System.out.println(s);
                            String confirm = readText("Type YES to delete: ");
                            if (confirm.equalsIgnoreCase("YES")) {
                                manager.deleteStudent(id);
                                System.out.println("Student deleted and file updated.");
                            } else System.out.println("Deletion cancelled.");
                        }
                        break;
                    }
                    case 6:
                        System.out.println("Goodbye! Your changes have already been saved.");
                        return;
                    default: break;
                }
            } catch (IOException e) {
                System.out.println("Could not save changes: " + e.getMessage());
                System.out.println("The in-memory records were not changed. Check file permissions and disk space.");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid student data: " + e.getMessage());
            }
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                System.out.println("Input ended. Exiting.");
                System.exit(0);
            }
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Please enter a whole number between " + min + " and " + max + ".");
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                System.out.println("Input ended. Exiting.");
                System.exit(0);
            }
            String value = scanner.nextLine().trim();
            if (!value.isEmpty() && value.length() <= 100 && !value.contains("|")) return value;
            System.out.println("Enter 1-100 characters; the | symbol is not allowed.");
        }
    }
}
