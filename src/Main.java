
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManagement sm = new StudentManagement();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Course: ");
                    String course = sc.next();

                    Stu student = new Stu(id, name, age, course);
                    sm.addStudent(student);
                    break;

                case 2:
                    sm.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID to search: ");
                    id = sc.nextInt();

                    sm.searchStudent(id);
                    break;

                case 4:
                    System.out.print("Enter Student ID to update: ");
                    id = sc.nextInt();

                    System.out.print("Enter New Name: ");
                    name = sc.next();

                    System.out.print("Enter New Age: ");
                    age = sc.nextInt();

                    System.out.print("Enter New Course: ");
                    course = sc.next();

                    sm.updateStudent(id, name, age, course);
                    break;

                case 5:
                    System.out.print("Enter Student ID to delete: ");
                    id = sc.nextInt();

                    sm.deleteStudent(id);
                    break;

                case 6:
                    System.out.println("Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
