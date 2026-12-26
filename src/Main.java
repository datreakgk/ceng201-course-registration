// Main class to run and verify each task's test scenario step by step.
public class Main {

    public static void main(String[] args) {
        runTask1();
        System.out.println();
        runTask2();
        System.out.println();
        runTask3();
        System.out.println();
        runTask4();
    }

    // Task 1 test: add 5 students, remove 1 by ID, search 1 by ID, and print final list.
    public static void runTask1() {
        System.out.println("=== TASK 1 ===");

        StudentList list = new StudentList();

        list.addStudent(new Student(101, "Ali Yilmaz", "CENG", 3.45, 60));
        list.addStudent(new Student(102, "Ayse Demir", "CENG", 3.80, 90));
        list.addStudent(new Student(103, "Mehmet Kaya", "EEE", 2.95, 45));
        list.addStudent(new Student(104, "Zeynep Celik", "ME", 3.60, 75));
        list.addStudent(new Student(105, "Can Ozturk", "CENG", 2.40, 30));

        System.out.println("Initial student list:");
        list.printList();

        System.out.println("\nRemoving student with ID 103:");
        list.removeStudent(103);

        System.out.println("\nSearching for student with ID 102:");
        Student found = list.findStudent(102);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Student not found.");
        }

        System.out.println("\nFinal student list:");
        list.printList();
        System.out.println("=== END OF TASK 1 ===");
    }

    // Task 2 test: enqueue 8 requests, dequeue 3 and print them, then print remaining 5.
    public static void runTask2() {
        System.out.println("=== TASK 2 ===");

        RegistrationQueue queue = new RegistrationQueue();

        queue.enqueue(new RegistrationRequest(101, "CENG201"));
        queue.enqueue(new RegistrationRequest(102, "CENG203"));
        queue.enqueue(new RegistrationRequest(103, "MATH201"));
        queue.enqueue(new RegistrationRequest(104, "CENG201"));
        queue.enqueue(new RegistrationRequest(105, "PHYS101"));
        queue.enqueue(new RegistrationRequest(106, "CENG205"));
        queue.enqueue(new RegistrationRequest(107, "HIST101"));
        queue.enqueue(new RegistrationRequest(108, "CENG201"));

        System.out.println("Initial queue size: " + queue.size());

        System.out.println("\nDequeuing 3 requests:");
        for (int i = 1; i <= 3; i++) {
            RegistrationRequest processed = queue.dequeue();
            System.out.println("Dequeued #" + i + ": " + processed);
        }

        System.out.println("\nRemaining queue (size = " + queue.size() + "):");
        queue.printQueue();
        System.out.println("=== END OF TASK 2 ===");
    }

    // Task 3 test: push 5 drop records, pop 2 and print them, then print remaining 3.
    public static void runTask3() {
        System.out.println("=== TASK 3 ===");

        DropStack stack = new DropStack();

        stack.push(new DropRecord(101, "CENG201"));
        stack.push(new DropRecord(102, "MATH201"));
        stack.push(new DropRecord(103, "PHYS101"));
        stack.push(new DropRecord(104, "CENG205"));
        stack.push(new DropRecord(105, "HIST101"));

        System.out.println("Initial stack size: " + stack.size());
        System.out.println("Top record (peek): " + stack.peek());

        System.out.println("\nPopping 2 drop records:");
        for (int i = 1; i <= 2; i++) {
            DropRecord popped = stack.pop();
            System.out.println("Popped #" + i + ": " + popped);
        }

        System.out.println("\nRemaining drop stack (size = " + stack.size() + "):");
        stack.printStack();
        System.out.println("=== END OF TASK 3 ===");
    }

    // Task 4 test: integrate all structures with 10 students, 5 requests, 2 drops, 4 processes, and GPA sort.
    public static void runTask4() {
        System.out.println("=== TASK 4 ===");

        UniversitySystem system = new UniversitySystem();

        // Add 10 students with mixed GPAs
        system.addStudent(new Student(201, "Elif Aydin", "CENG", 3.10, 55));
        system.addStudent(new Student(202, "Burak Yildiz", "EEE", 3.85, 92));
        system.addStudent(new Student(203, "Selin Arslan", "CENG", 2.75, 48));
        system.addStudent(new Student(204, "Mert Sahin", "ME", 3.50, 72));
        system.addStudent(new Student(205, "Deniz Kurt", "CENG", 3.92, 105));
        system.addStudent(new Student(206, "Ece Tas", "IE", 2.45, 36));
        system.addStudent(new Student(207, "Kaan Polat", "CENG", 3.50, 68));
        system.addStudent(new Student(208, "Nazli Koc", "EEE", 3.30, 64));
        system.addStudent(new Student(209, "Emre Aksoy", "ME", 2.90, 51));
        system.addStudent(new Student(210, "Irem Yilmaz", "CENG", 3.68, 84));

        // Add 5 registration requests (ID 999 is not registered, to demonstrate the error case)
        system.addRegistrationRequest(new RegistrationRequest(201, "CENG201"));
        system.addRegistrationRequest(new RegistrationRequest(205, "CENG301"));
        system.addRegistrationRequest(new RegistrationRequest(999, "CENG201"));
        system.addRegistrationRequest(new RegistrationRequest(202, "EEE204"));
        system.addRegistrationRequest(new RegistrationRequest(210, "CENG205"));

        // Add 2 course-drop records
        system.addDropRecord(new DropRecord(203, "PHYS102"));
        system.addDropRecord(new DropRecord(206, "MATH102"));

        // Process 4 out of 5 requests (1 request remains in the queue)
        System.out.println("Processing 4 registration requests:");
        for (int i = 1; i <= 4; i++) {
            System.out.print("Process #" + i + ": ");
            system.processRegistrationRequest();
        }

        // Print the full system state before sorting
        System.out.println();
        system.printSystemState();

        // Sort students by GPA and print the sorted list
        System.out.println();
        system.sortStudentsByGpa();
        system.printSortedStudents();

        System.out.println("=== END OF TASK 4 ===");
    }
}
