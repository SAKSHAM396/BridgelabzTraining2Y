public class ReservationQueue {
    private static class Node {
        String studentName;
        Node next;
        Node(String studentName) {
            this.studentName = studentName;
        }
    }

    private Node front;
    private Node rear;

    // Enqueue at rear in O(1) time.
    public void joinWaitlist(String studentName) {
        Node node = new Node(studentName);
        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
    }

    // Dequeue from front in O(1) time; returns null if empty.
    public String allocateBook() {
        if (front == null) return null;
        String name = front.studentName;
        front = front.next;
        if (front == null) rear = null;
        return name;
    }

    public void displayWaitlist() {
        System.out.print("Current Waitlist: ");
        Node current = front;
        while (current != null) {
            System.out.print(current.studentName);
            current = current.next;
            if (current != null) System.out.print(" -> ");
        }
        System.out.println();
    }
}
