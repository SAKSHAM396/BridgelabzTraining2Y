import java.util.ArrayDeque;
import java.util.Deque;

public class SortStackUsingRecursion {
    public static void sort(Deque<Integer> stack) {
        if (stack.isEmpty()) return;
        int x = stack.pop();
        sort(stack);
        insertSorted(stack, x);
    }

    private static void insertSorted(Deque<Integer> stack, int x) {
        if (stack.isEmpty() || stack.peek() <= x) {
            stack.push(x);
            return;
        }
        int top = stack.pop();
        insertSorted(stack, x);
        stack.push(top);
    }

    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(3);
        stack.push(1);
        stack.push(4);
        stack.push(2);
        sort(stack);
        System.out.println(stack); // [1, 2, 3, 4] (top is first)
    }
}
