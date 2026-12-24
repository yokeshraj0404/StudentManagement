import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    String department;
    int age;

    Student(int id, String name, String department, int age) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.age = age;
    }

    void display() {
        System.out.println("ID: " + id + " | Name: " + name
                + " | Department: " + department + " | Age: " + age);
    }
}

public class Main {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Delete Student by ID");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number from 1 to 5.");
                continue;
            }

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    System.out.println("Thank you for using Student Management System!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void addStudent() {
        try {
            System.out.print("Enter student ID: ");
            int id = Integer.parseInt(input.nextLine());

            if (findStudent(id) != null) {
                System.out.println("That student ID already exists.");
                return;
            }

            System.out.print("Enter student name: ");
            String name = input.nextLine();

            System.out.print("Enter department: ");
            String department = input.nextLine();

            System.out.print("Enter age: ");
            int age = Integer.parseInt(input.nextLine());

            students.add(new Student(id, name, department, age));
            System.out.println("Student added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("ID and age must be numbers. Student was not added.");
        }
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (Student student : students) {
            student.display();
        }
    }

    static void searchStudent() {
        System.out.print("Enter student ID to search: ");
        try {
            int id = Integer.parseInt(input.nextLine());
            Student student = findStudent(id);
            if (student == null) {
                System.out.println("Student not found.");
            } else {
                System.out.println("Student found:");
                student.display();
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric ID.");
        }
    }

    static void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        try {
            int id = Integer.parseInt(input.nextLine());
            Student student = findStudent(id);
            if (student == null) {
                System.out.println("Student not found.");
            } else {
                students.remove(student);
                System.out.println("Student deleted successfully!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric ID.");
        }
    }

    static Student findStudent(int id) {
        for (Student student : students) {
            if (student.id == id) {
                return student;
            }
        }
        return null;
    }
}
