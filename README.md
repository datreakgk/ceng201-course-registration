# CENG 201 — University Course Registration System

**Topic 1** project for CENG 201 (Data Structures). All required data structures and sorting logic are implemented **from scratch in Java** without using standard library collection classes (`LinkedList`, `Queue`, `Stack`, etc.).

## Data Structures & Algorithms Used

- **Singly Linked List** (`StudentList`): Stores registered students, supports insertion, deletion by ID, linear search, and printing.
- **Queue (FIFO)** (`RegistrationQueue`): Manages course registration requests in First-In, First-Out order using `head` and `tail` pointers (`O(1)` `enqueue` and `dequeue`).
- **Stack (LIFO)** (`DropStack`): Manages course-drop records in Last-In, First-Out order using a `top` pointer (`O(1)` `push`, `pop`, and `peek`).
- **Insertion Sort** (`StudentList.sortByGpa`): Sorts registered students by GPA from highest to lowest in-place (`O(n^2)` time, `O(1)` extra space, stable).

## Project Structure

```text
ceng201-course-registration/
├── .gitignore
├── README.md
└── src/
    ├── Student.java               # Student model (ID, name, department, GPA, completed credits)
    ├── StudentNode.java           # Node wrapper for StudentList
    ├── StudentList.java           # Custom singly linked list + insertion sort by GPA
    ├── RegistrationRequest.java   # Course registration request with timestamp
    ├── RequestNode.java           # Node wrapper for RegistrationQueue
    ├── RegistrationQueue.java     # Custom FIFO queue with head and tail pointers
    ├── DropRecord.java            # Course drop record with timestamp
    ├── DropNode.java              # Node wrapper for DropStack
    ├── DropStack.java             # Custom LIFO stack with top pointer
    ├── UniversitySystem.java      # Integrates StudentList, RegistrationQueue, and DropStack
    └── Main.java                  # Test scenarios for Tasks 1, 2, 3, and 4
```

## How to Compile and Run

From the `src` directory:

```bash
javac *.java
java Main
```

`Main` runs `runTask1()`, `runTask2()`, `runTask3()`, and `runTask4()` sequentially and prints each task's output clearly to the console.
