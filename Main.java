
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    // Method to read integer input
    public static int readInteger(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine());
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    // Method to add student details
    public static void addStudents() {

        int count = readInteger("Enter number of students: ");

        while (count <= 0) {
            System.out.println("Enter a positive number!");
            count = readInteger("Enter number of students: ");
        }

        for (int i = 0; i < count; i++) {

            System.out.println("\nEnter Student " + (i + 1) + " Details");

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine().trim();

            while (name.isEmpty()) {
                System.out.print("Name cannot be empty. Enter name: ");
                name = sc.nextLine().trim();
            }

            int rollNumber;

            while (true) {

                rollNumber = readInteger("Enter Roll Number: ");

                boolean duplicate = false;

                for (Student s : students) {
                    if (s.getRollNumber() == rollNumber) {
                        duplicate = true;
                        break;
                    }
                }

                if (rollNumber > 0 && !duplicate) {
                    break;
                }

                System.out.println(
                    "Invalid or duplicate roll number! Try again."
                );
            }

            int[] marks = new int[5];

            // Read and validate marks for five subjects
            for (int j = 0; j < 5; j++) {

                while (true) {

                    int mark = readInteger(
                        "Enter Subject " + (j + 1) + " Marks: "
                    );

                    if (mark >= 0 && mark <= 100) {
                        marks[j] = mark;
                        break;
                    }
                    else {
                        System.out.println(
                            "Invalid marks! Enter marks between 0 and 100."
                        );
                    }
                }
            }

            Student student = new Student(name, rollNumber, marks);

            students.add(student);

            System.out.println("Student added successfully!");
        }
    }

    // Method to display student reports
    public static void displayReports() {

        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }

        System.out.println("\n========== STUDENT REPORT ==========");

        System.out.printf(
            "%-15s %-10s %-10s %-12s %-8s%n",
            "Name", "Roll No", "Total", "Percentage", "Grade"
        );

        System.out.println(
            "----------------------------------------------------------"
        );

        for (Student s : students) {
            s.displayReport();
        }
    }

    // Method to find class topper
    public static void findTopper() {

        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }

        Student topper = students.get(0);

        for (Student s : students) {

            if (s.calculateTotal() > topper.calculateTotal()) {
                topper = s;
            }
        }

        System.out.println("\n========== CLASS TOPPER ==========");

        System.out.println("Name        : " + topper.getName());
        System.out.println("Roll Number : " + topper.getRollNumber());
        System.out.println("Total Marks : " + topper.calculateTotal());

        System.out.println(
            "Percentage  : " + topper.calculatePercentage() + "%"
        );

        System.out.println("Grade       : " + topper.calculateGrade());
    }

    // Method to search student by roll number
    public static void searchStudent() {

        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }

        int roll = readInteger("Enter Roll Number to Search: ");

        boolean found = false;

        for (Student s : students) {

            if (s.getRollNumber() == roll) {

                System.out.println("\nStudent Found!");

                System.out.printf(
                    "%-15s %-10s %-10s %-12s %-8s%n",
                    "Name", "Roll No", "Total", "Percentage", "Grade"
                );

                s.displayReport();

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // Main method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n====================================");
            System.out.println("       STUDENT MANAGEMENT SYSTEM");
            System.out.println("====================================");

            System.out.println("1. Add Students");
            System.out.println("2. Display Student Reports");
            System.out.println("3. Find Class Topper");
            System.out.println("4. Search Student by Roll Number");
            System.out.println("5. Exit");

            int choice = readInteger("Enter Your Choice: ");

            switch (choice) {

                case 1:
                    addStudents();
                    break;

                case 2:
                    displayReports();
                    break;

                case 3:
                    findTopper();
                    break;

                case 4:
                    searchStudent();
                    break;

                case 5:
                    System.out.println(
                        "Thank you for using Student Management System!"
                    );
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
