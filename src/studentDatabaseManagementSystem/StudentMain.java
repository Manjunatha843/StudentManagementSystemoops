package studentDatabaseManagementSystem;

import java.util.Scanner;

public class StudentMain {

    public static void main(String[] args) {

        StudentDatabase db = new StudentDatabase();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== STUDENT DATABASE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    db.addStudent();
                    break;
                case 2:
                    db.viewStudent();
                    break;
                case 3:
                    db.updateStudent();
                    break;
                case 4:
                    db.deleteStudent();
                    break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}