import java.util.Locale;

/**
 * Represents a student registered in the University Course Registration System.
 * Stores personal details and academic standing used for lookup and GPA sorting.
 */
public class Student {

    private final int studentId;        // Unique student ID used by findStudent and removeStudent
    private final String name;          // Student's full name
    private final String department;    // Academic department code or name (e.g., CENG)
    private final double gpa;           // Current cumulative GPA used for sorting in Task 4
    private final int completedCredits; // Total number of credits successfully completed

    /**
     * Creates a new Student instance with all required academic and identity fields.
     */
    public Student(int studentId, String name, String department, double gpa, int completedCredits) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;
    }

    /** Returns the unique student ID. */
    public int getStudentId() {
        return studentId;
    }

    /** Returns the student's full name. */
    public String getName() {
        return name;
    }

    /** Returns the student's department. */
    public String getDepartment() {
        return department;
    }

    /** Returns the student's current GPA. */
    public double getGpa() {
        return gpa;
    }

    /** Returns the number of completed credits. */
    public int getCompletedCredits() {
        return completedCredits;
    }

    /**
     * Returns a single-line formatted summary of the student.
     * Uses Locale.US so GPA always prints with a decimal point (e.g., 3.45)
     * even on systems whose default locale uses a comma.
     */
    @Override
    public String toString() {
        return String.format(Locale.US,
                "ID: %d | Name: %s | Dept: %s | GPA: %.2f | Credits: %d",
                studentId, name, department, gpa, completedCredits);
    }

}
