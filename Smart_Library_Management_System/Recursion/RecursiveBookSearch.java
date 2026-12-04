import java.util.Locale;

public class RecursiveBookSearch {
    // Recursion only for traversal: no loops.
    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null || query == null) return 0;

        int found = 0;
        if (head.data.title.toLowerCase(Locale.ROOT)
                .contains(query.toLowerCase(Locale.ROOT))) {
            System.out.println("Found: " + head.data);
            found = 1;
        }
        return found + searchByTitleRecursive(head.next, query);
    }
}
