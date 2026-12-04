public class BookCatalog {
    // Removes duplicate IDs from a list sorted by bookId in-place: O(n) time, O(1) space.
    public static BookNode removeDuplicates(BookNode head) {
        BookNode current = head;
        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }

    public static void display(BookNode head) {
        BookNode current = head;
        while (current != null) {
            System.out.print(current.data);
            current = current.next;
            System.out.print(current == null ? " -> null" : " -> ");
        }
        if (head == null) System.out.println("null");
        else System.out.println();
    }
}
