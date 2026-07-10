import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    
    // Add a new Student
static void addStudent() {

    System.out.print("Enter ID: ");
    int id = sc.nextInt();
    sc.nextLine();

    // Check the Valid ID
    if (id <= 0) {
        System.out.println("Invalid ID! ID must be greater than 0.");
        return;
    }

    // Check Duplicate ID
    for (Student s : students) {
        if (s.getId() == id) {
            System.out.println("Student ID already exists!");
            return;
        }
    }

    System.out.print("Enter Name: ");
    String name = sc.nextLine();

    // Validate Name
    if (name.trim().isEmpty()) {
        System.out.println("Name cannot be empty.");
        return;
    }

    System.out.print("Enter Age: ");
    int age = sc.nextInt();
    sc.nextLine();

    // Check the Age
    if (age <= 0) {
        System.out.println("Invalid Age! Age must be greater than 0.");
        return;
    }

    System.out.print("Enter Course: ");
    String course = sc.nextLine();

    // Validate Course
    if (course.trim().isEmpty()) {
        System.out.println("Course cannot be empty.");
        return;
    }

    Student student = new Student(id, name, age, course);

    students.add(student);

    System.out.println("Student Added Successfully.");
}

    // View Students
    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Student Records Found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    // Search Student
    static void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (Student s : students) {

            if (s.getId() == id) {

                System.out.println("Student Found");
                s.display();
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    // Update Student
    static void updateStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {

            if (s.getId() == id) {

                System.out.print("Enter New Name: ");
                s.setName(sc.nextLine());

                System.out.print("Enter New Age: ");
                s.setAge(sc.nextInt());
                sc.nextLine();

                System.out.print("Enter New Course: ");
                s.setCourse(sc.nextLine());

                System.out.println("Student Updated Successfully.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    // Delete Student
    static void deleteStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student studentToDelete = null;

        for (Student s : students) {

            if (s.getId() == id) {
                studentToDelete = s;
                break;
            }
        }

        if (studentToDelete != null) {
            students.remove(studentToDelete);
            System.out.println("Student Deleted Successfully.");
        } else {
            System.out.println("Student Not Found.");
        }
    }

    // Menu
    static void menu() {

        while (true) {

            System.out.println("\n========== Student Management System ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    public static void main(String[] args) {
        menu();
    }
}