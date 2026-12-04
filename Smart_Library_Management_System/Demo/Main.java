public class Main {
    public static void main(String[] args) {
        Book b101 = new Book(101, "Data Structures", "Mark", 400.0);
        Book duplicate101 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b102 = new Book(102, "Java Basics", "James", 300.0);
        Book b103 = new Book(103, "Python Guide", "Guido", 600.0);
        Book b104 = new Book(104, "Database Systems", "Raghu", 500.0);
        Book b105 = new Book(105, "Computer Networks", "Andrew", 700.0);

        System.out.println("1. UNIQUE CATALOG:");
        BookNode head = new BookNode(b101);
        head.next = new BookNode(duplicate101);
        head.next.next = new BookNode(b102);
        head.next.next.next = new BookNode(b103);
        head.next.next.next.next = new BookNode(b104);
        head.next.next.next.next.next = new BookNode(b105);
        head = BookCatalog.removeDuplicates(head);
        BookCatalog.display(head);

        System.out.println("\n2. RECURSIVE SEARCH RESULTS FOR 'data':");
        int matches = RecursiveBookSearch.searchByTitleRecursive(head, "data");
        System.out.println("Total Matches Found: " + matches);

        System.out.println("\n3. BROWSING HISTORY:");
        ReadingHistory history = new ReadingHistory();
        history.addHistory(b101);
        history.addHistory(b102);
        history.addHistory(b104);
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();

        System.out.println("\n4. BOOK RETURN DROP-BOX:");
        ReturnStack returns = new ReturnStack();
        returns.returnBook(b101);
        returns.returnBook(b103);
        returns.returnBook(b105);
        System.out.println("Top of Drop-Box: " + returns.peekTopReturn());
        System.out.println("Processed Return: " + returns.processReturn());
        System.out.println("Next Top of Drop-Box: " + returns.peekTopReturn());

        System.out.println("\n5. RESERVATION WAITLIST:");
        ReservationQueue waitlist = new ReservationQueue();
        waitlist.joinWaitlist("Aarav");
        waitlist.joinWaitlist("Priya");
        waitlist.joinWaitlist("Rohan");
        System.out.println("Allocated book to: " + waitlist.allocateBook());
        waitlist.displayWaitlist();
    }
}
