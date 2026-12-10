import java.util.Locale;

public class Student {

    // 1. FIELDS
    private int studentId;
    private String name;
    private String department;
    private double gpa;
    private int completedCredits;

    // 2. CONSTRUCTOR
    public Student(int studentId, String name, String department, double gpa, int completedCredits) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;
    }

    // 3. GETTERS
    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCompletedCredits() {
        return completedCredits;
    }

    // 4. toString()
    @Override
    public String toString() {
        return String.format(Locale.US,
                "ID: %d | Name: %s | Dept: %s | GPA: %.2f | Credits: %d",
                studentId, name, department, gpa, completedCredits);
    }

}
