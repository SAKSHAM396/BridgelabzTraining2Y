public class ReturnStack {
    private static class Node {
        Book data;
        Node next;
        Node(Book data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node top;

    // Push at top in O(1) time.
    public void returnBook(Book book) {
        top = new Node(book, top);
    }

    // Pop and return the top book.
    public Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }
        Book book = top.data;
        top = top.next;
        return book;
    }

    // Peek without removing.
    public Book peekTopReturn() {
        return top == null ? null : top.data;
    }
}
