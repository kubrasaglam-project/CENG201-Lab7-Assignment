package LAB7_Exercise2;

public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    // Insert a student at the end.
    public void insertEnd(Student student) {
        Node newNode = new Node(student);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // Search for a student using studentId.
    public Student search(int studentId) {
        Node current = head;

        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    // Update a student's grade.
    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);

        if (student != null) {
            student.grade = newGrade;
            return true;
        }

        return false;
    }

    // Delete a student using studentId.
    public boolean delete(int studentId) {
        Node current = head;

        while (current != null && current.data.studentId != studentId) {
            current = current.next;
        }

        if (current == null) {
            return false;
        }

        if (current == head) {
            head = current.next;
        } else {
            current.prev.next = current.next;
        }

        if (current == tail) {
            tail = current.prev;
        } else {
            current.next.prev = current.prev;
        }

        return true;
    }

    // Display records from head to tail.
    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // Implement Selection Sort (iterative).
    public void selectionSort() {
        for (Node i = head; i != null; i = i.next) {
            Node minNode = i;

            for (Node j = i.next; j != null; j = j.next) {
                if (j.data.grade < minNode.data.grade) {
                    minNode = j;
                }
            }

            if (minNode != i) {
                Student temp = i.data;
                i.data = minNode.data;
                minNode.data = temp;
            }
        }
    }

    // Implement Insertion Sort (iterative).
    public void insertionSort() {
        if (head == null) {
            return;
        }

        Node current = head.next;

        while (current != null) {
            Student key = current.data;
            Node prevNode = current.prev;

            while (prevNode != null && prevNode.data.grade > key.grade) {
                prevNode.next.data = prevNode.data;
                prevNode = prevNode.prev;
            }

            if (prevNode == null) {
                head.data = key;
            } else {
                prevNode.next.data = key;
            }

            current = current.next;
        }
    }
}