import java.util.ArrayDeque;
import java.util.Deque;

public class QueueUsingStacks {
    private final Deque<Integer> in = new ArrayDeque<>();
    private final Deque<Integer> out = new ArrayDeque<>();

    public void enqueue(int x) {
        in.push(x);
    }

    public int dequeue() {
        moveIfNeeded();
        if (out.isEmpty()) throw new IllegalStateException("Queue is empty");
        return out.pop();
    }

    public int peek() {
        moveIfNeeded();
        if (out.isEmpty()) throw new IllegalStateException("Queue is empty");
        return out.peek();
    }

    public boolean isEmpty() {
        return in.isEmpty() && out.isEmpty();
    }

    private void moveIfNeeded() {
        if (out.isEmpty()) {
            while (!in.isEmpty()) out.push(in.pop());
        }
    }

    public static void main(String[] args) {
        QueueUsingStacks q = new QueueUsingStacks();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println(q.dequeue()); // 10
        System.out.println(q.peek());    // 20
    }
}
