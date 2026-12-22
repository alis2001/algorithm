/******************************************************************************
 *  Compilation:  javac SeparateChainingHashST.java
 *
 *  Algorithm 3.5 — hashing with separate chaining (Algorithms 4e, p. 465).
 *
 ******************************************************************************/

public class SeparateChainingHashST<Key, Value> {
    private int N;                                // number of key-value pairs
    private int M;                                // hash table size
    private SequentialSearchST<Key, Value>[] st;  // array of ST objects

    public SeparateChainingHashST() {
        this(997);
    }

    public SeparateChainingHashST(int M) {
        // Create M linked lists.
        this.M = M;
        st = (SequentialSearchST<Key, Value>[]) new SequentialSearchST[M];
        for (int i = 0; i < M; i++)
            st[i] = new SequentialSearchST();
    }

    private int hash(Key key) {
        return (key.hashCode() & 0x7fffffff) % M;
    }

    public Value get(Key key) {
        return (Value) st[hash(key)].get(key);
    }

    public void put(Key key, Value val) {
        st[hash(key)].put(key, val);
    }

    public void delete(Key key) {
        // Book p. 468: hash to the list, then delete from that table.
        st[hash(key)].delete(key);
    }

    public Iterable<Key> keys() {
        // Book leaves this as Exercise 3.4.19.
        java.util.ArrayList<Key> queue = new java.util.ArrayList<Key>();
        for (int i = 0; i < M; i++)
            for (Key key : st[i].keys())
                queue.add(key);
        return queue;
    }
}
