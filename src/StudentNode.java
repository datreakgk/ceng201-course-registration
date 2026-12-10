/**
 * Represents a single node in the singly linked list (StudentList).
 * Wraps a Student object and a reference to the next node in the chain.
 */
public class StudentNode {

    // Package-private fields allow StudentList (in the same package) to access
    // node.data and node.next directly without extra getter/setter boilerplate.
    Student data;     // The Student record stored in this node
    StudentNode next; // Reference to the next node in the list (null at the end)

    /**
     * Creates a new node holding the given student, with next initialized to null.
     */
    public StudentNode(Student data) {
        this.data = data;
        this.next = null;
    }

}
