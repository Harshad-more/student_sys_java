
import java.util.ArrayList;

public class StudentManagement {

    // Store multiple student objects
    private ArrayList<Stu> students = new ArrayList<>();

    // Add student
    public void addStudent(Stu student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    // Display all students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Stu student : students) {
            System.out.println("ID: " + student.getId());
            System.out.println("Name: " + student.getName());
            System.out.println("Age: " + student.getAge());
            System.out.println("Course: " + student.getCourse());
            System.out.println("-----------------------");
        }
    }

    // Search student by ID
    public void searchStudent(int id) {

        for (Stu student : students) {

            if (student.getId() == id) {
                System.out.println("Student Found!");
                System.out.println("Name: " + student.getName());
                System.out.println("Age: " + student.getAge());
                System.out.println("Course: " + student.getCourse());
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Update student details
    public void updateStudent(int id, String name, int age, String course) {

        for (Stu student : students) {

            if (student.getId() == id) {
                student.setName(name);
                student.setAge(age);
                student.setCourse(course);

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Delete student
    public void deleteStudent(int id) {

        for (Stu student : students) {

            if (student.getId() == id) {
                students.remove(student);
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }
}

