package studentDatabaseManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentDatabase implements DatabaseOperations {

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    @Override
    public void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();
        sc.nextLine();  // consume newline

        Student s = new Student(id, name, course, marks);
        students.add(s);

        System.out.println("Student added successfully!\n");
    }

    @Override
    public void viewStudent() {
        if (students.isEmpty()) {
            System.out.println("No student records found.\n");
            return;
        }

        for (Student s : students) {
            s.displayInfo(true);  // Polymorphism
            System.out.println("---------------------------------");
        }
    }

    @Override
    public void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        String id = sc.nextLine();

        for (Student s : students) {
            if (s.id.equals(id)) {
                System.out.print("Enter new course: ");
                s.setCourse(sc.nextLine());

                System.out.print("Enter new marks: ");
                s.setMarks(sc.nextDouble());
                sc.nextLine();

                System.out.println("Student record updated successfully!\n");
                return;
            }
        }
        System.out.println("Student not found!\n");
    }

    @Override
    public void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        String id = sc.nextLine();

        for (Student s : students) {
            if (s.id.equals(id)) {
                students.remove(s);
                System.out.println("Student record deleted successfully!\n");
                return;
            }
        }

        System.out.println("Student not found!\n");
    }
}
