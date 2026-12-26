// Custom singly linked list to keep track of registered students.
public class StudentList {

    private StudentNode head; // points to the first student in the list

    public StudentList() {
        this.head = null;
    }

    // Adds a new student to the end of the list.
    // Adding to the end keeps students in insertion order (O(n)),
    // while adding to the front would be O(1) but reverse the order.
    public void addStudent(Student s) {
        if (s == null) {
            System.out.println("Cannot add a null student.");
            return;
        }

        StudentNode newNode = new StudentNode(s);

        if (head == null) {
            head = newNode;
            return;
        }

        // walk until the last node
        StudentNode current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Removes a student by ID.
    // Because nodes only point forward, we also keep "previous" to unlink the matched node.
    public void removeStudent(int id) {
        if (head == null) {
            System.out.println("List is empty, nothing to remove.");
            return;
        }

        // if the head itself matches, just move head to the next node
        if (head.data.getStudentId() == id) {
            head = head.next;
            System.out.println("Removed student with ID: " + id);
            return;
        }

        StudentNode previous = head;
        StudentNode current = head.next;

        while (current != null) {
            if (current.data.getStudentId() == id) {
                previous.next = current.next; // unlink current node
                System.out.println("Removed student with ID: " + id);
                return;
            }
            previous = current;
            current = current.next;
        }

        System.out.println("Student with ID " + id + " not found.");
    }

    // Searches for a student by ID and returns it (returns null if not found).
    public Student findStudent(int id) {
        StudentNode current = head;
        while (current != null) {
            if (current.data.getStudentId() == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    // Prints all students in the list from head to end.
    public void printList() {
        if (head == null) {
            System.out.println("Student list is empty.");
            return;
        }

        StudentNode current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // Sorts the student list from highest GPA to lowest GPA using Insertion Sort.
    // We build a new sorted chain by taking each node from the original list and inserting it
    // into its right spot. No extra array is needed, so extra space is O(1) and time is O(n^2).
    // Using > for the head check and >= inside the loop keeps equal-GPA students in original order (stable).
    public void sortByGpa() {
        // 0 or 1 student is already sorted
        if (head == null || head.next == null) {
            return;
        }

        StudentNode sorted = null; // head of the newly built sorted list
        StudentNode current = head;

        while (current != null) {
            // save the next node before we change current.next
            StudentNode next = current.next;

            // if sorted is empty or current has a strictly higher GPA than sorted head, insert at front
            if (sorted == null || current.data.getGpa() > sorted.data.getGpa()) {
                current.next = sorted;
                sorted = current;
            } else {
                // otherwise walk until we find the last node with GPA >= current's GPA
                StudentNode temp = sorted;
                while (temp.next != null && temp.next.data.getGpa() >= current.data.getGpa()) {
                    temp = temp.next;
                }
                current.next = temp.next;
                temp.next = current;
            }

            current = next;
        }

        head = sorted;
    }
}
