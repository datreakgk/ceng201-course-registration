// Integrates StudentList, RegistrationQueue, and DropStack into one university registration system (Task 4).
public class UniversitySystem {

    private StudentList students;     // linked list holding all registered students
    private RegistrationQueue queue;  // FIFO queue for pending course registration requests
    private DropStack drops;          // LIFO stack for recent course drop records

    // Initializes all three data structures when the system starts.
    public UniversitySystem() {
        this.students = new StudentList();
        this.queue = new RegistrationQueue();
        this.drops = new DropStack();
    }

    // Registers a new student into the system's student list.
    public void addStudent(Student student) {
        students.addStudent(student);
    }

    // Adds a new course registration request to the waiting queue (FIFO).
    public void addRegistrationRequest(RegistrationRequest request) {
        queue.enqueue(request);
    }

    // Pushes a new course drop record onto the drop stack (LIFO).
    public void addDropRecord(DropRecord record) {
        drops.push(record);
    }

    // Processes the oldest pending registration request from the queue.
    // Checks whether the requesting student actually exists in StudentList before approving.
    public void processRegistrationRequest() {
        RegistrationRequest request = queue.dequeue();
        if (request == null) {
            System.out.println("No pending registration requests.");
            return;
        }

        Student student = students.findStudent(request.getStudentId());
        if (student == null) {
            System.out.println("Registration rejected: Student with ID "
                    + request.getStudentId() + " not found for course " + request.getCourseCode() + ".");
        } else {
            System.out.println("Registration approved: " + student.getName()
                    + " (ID: " + student.getStudentId() + ") registered for " + request.getCourseCode() + ".");
        }
    }

    // Prints the current contents of the student list, registration queue, and drop stack.
    public void printSystemState() {
        System.out.println("--- CURRENT SYSTEM STATE ---");
        System.out.println("Registered Students:");
        students.printList();

        System.out.println("\nPending Registration Queue (size = " + queue.size() + "):");
        queue.printQueue();

        System.out.println("\nCourse Drop Stack (size = " + drops.size() + "):");
        drops.printStack();
    }

    // Sorts registered students by GPA in descending order (delegates to StudentList).
    public void sortStudentsByGpa() {
        students.sortByGpa();
    }

    // Prints the student list after sorting by GPA.
    public void printSortedStudents() {
        System.out.println("--- STUDENTS SORTED BY GPA (HIGH TO LOW) ---");
        students.printList();
    }
}
