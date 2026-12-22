/******************************************************************************
 *  Compilation:  javac SequentialSearchST.java
 *
 *  Algorithm 3.1 — sequential search with an unordered linked list.
 *  SeparateChainingHashST (Algorithm 3.5) stores one of these in each bucket.
 *
 ******************************************************************************/

public class SequentialSearchST<Key, Value> {
    private Node first;      // first node in the linked list

    private class Node {     // linked-list node
        Key key;
        Value val;
        Node next;

        public Node(Key key, Value val, Node next) {
            this.key  = key;
            this.val  = val;
            this.next = next;
        }
    }

    public Value get(Key key) {
        // Search for key, return associated value.
        for (Node x = first; x != null; x = x.next)
            if (key.equals(x.key))
                return x.val;    // search hit
        return null;             // search miss
    }

    public void put(Key key, Value val) {
        // Search for key. Update value if found; grow table if new.
        for (Node x = first; x != null; x = x.next)
            if (key.equals(x.key))
            {  x.val = val; return;  }      // Search hit: update val.
        first = new Node(key, val, first);  // Search miss: add new node.
    }

    public void delete(Key key) {
        // Book: reuse linked-list delete (Exercise 3.1.5).
        if (first == null) return;
        if (key.equals(first.key)) {
            first = first.next;
            return;
        }
        for (Node x = first; x.next != null; x = x.next) {
            if (key.equals(x.next.key)) {
                x.next = x.next.next;
                return;
            }
        }
    }

    public Iterable<Key> keys() {
        java.util.ArrayList<Key> queue = new java.util.ArrayList<Key>();
        for (Node x = first; x != null; x = x.next)
            queue.add(x.key);
        return queue;
    }
}
