public class CustomHashMap {
    private static class Node {
        int key, value;
        Node next;
        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node[] buckets = new Node[16];
    private int size = 0;

    private int index(int key) {
        return (key ^ (key >>> 16)) & (buckets.length - 1);
    }

    public void put(int key, int value) {
        if ((size + 1.0) / buckets.length > 0.75) resize();

        int i = index(key);
        for (Node cur = buckets[i]; cur != null; cur = cur.next) {
            if (cur.key == key) {
                cur.value = value;
                return;
            }
        }
        Node node = new Node(key, value);
        node.next = buckets[i];
        buckets[i] = node;
        size++;
    }

    public Integer get(int key) {
        for (Node cur = buckets[index(key)]; cur != null; cur = cur.next)
            if (cur.key == key) return cur.value;
        return null;
    }

    public boolean containsKey(int key) {
        return get(key) != null;
    }

    public void remove(int key) {
        int i = index(key);
        Node cur = buckets[i], prev = null;
        while (cur != null) {
            if (cur.key == key) {
                if (prev == null) buckets[i] = cur.next;
                else prev.next = cur.next;
                size--;
                return;
            }
            prev = cur;
            cur = cur.next;
        }
    }

    public int size() {
        return size;
    }

    private void resize() {
        Node[] old = buckets;
        buckets = new Node[old.length * 2];
        size = 0;
        for (Node head : old) {
            for (Node cur = head; cur != null; cur = cur.next)
                put(cur.key, cur.value);
        }
    }

    public static void main(String[] args) {
        CustomHashMap map = new CustomHashMap();
        map.put(1, 100);
        map.put(2, 200);
        map.put(1, 150);
        System.out.println(map.get(1));       // 150
        System.out.println(map.containsKey(2)); // true
        map.remove(2);
        System.out.println(map.size());       // 1
    }
}
