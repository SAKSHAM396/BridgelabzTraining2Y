public class ReadingHistory {
    private HistoryNode head;
    private HistoryNode tail;

    // Add at the end in O(1) time.
    public void addHistory(Book book) {
        HistoryNode node = new HistoryNode(book);
        if (head == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
    }

    // Find by ID and unlink the node; handles head, tail and middle cases.
    public boolean removeHistory(int bookId) {
        HistoryNode current = head;
        while (current != null && current.data.bookId != bookId) {
            current = current.next;
        }
        if (current == null) return false;

        if (current.prev == null) head = current.next;
        else current.prev.next = current.next;

        if (current.next == null) tail = current.prev;
        else current.next.prev = current.prev;

        return true;
    }

    public void displayForward() {
        System.out.print("History (Forward): ");
        HistoryNode current = head;
        while (current != null) {
            System.out.print(current.data);
            current = current.next;
            if (current != null) System.out.print(" <-> ");
        }
        System.out.println();
    }

    public void displayBackward() {
        System.out.print("History (Backward): ");
        HistoryNode current = tail;
        while (current != null) {
            System.out.print(current.data);
            current = current.prev;
            if (current != null) System.out.print(" <-> ");
        }
        System.out.println();
    }
}
