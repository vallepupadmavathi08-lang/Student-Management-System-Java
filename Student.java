
public class Student {

    // Student details
    private String name;
    private int rollNumber;
    private int[] marks;

    // Constructor
    public Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Get student name
    public String getName() {
        return name;
    }

    // Get student roll number
    public int getRollNumber() {
        return rollNumber;
    }

    // Calculate total marks
    public int calculateTotal() {
        int total = 0;

        for (int i = 0; i < 5; i++) {
            total = total + marks[i];
        }

        return total;
    }

    // Calculate percentage
    public double calculatePercentage() {
        return calculateTotal() / 5.0;
    }

    // Calculate grade
    public String calculateGrade() {

        double percentage = calculatePercentage();

        if (percentage >= 90) {
            return "A";
        }
        else if (percentage >= 75) {
            return "B";
        }
        else if (percentage >= 60) {
            return "C";
        }
        else if (percentage >= 40) {
            return "D";
        }
        else {
            return "F";
        }
    }

    // Display student report
    public void displayReport() {

        System.out.printf(
            "%-15s %-10d %-10d %-12.2f %-8s%n",
            name,
            rollNumber,
            calculateTotal(),
            calculatePercentage(),
            calculateGrade()
        );
    }
}
