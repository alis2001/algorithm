/******************************************************************************
 *  Compilation:  javac ST.java
 *
 *  Ordered symbol table used by §3.5 clients.
 *  The book uses the name ST as shorthand for the ordered table.
 *
 ******************************************************************************/

public class ST<Key extends Comparable<Key>, Value> {
    private BST<Key, Value> st;

    public ST() {
        st = new BST<Key, Value>();
    }

    public void put(Key key, Value val) {
        st.put(key, val);
    }

    public Value get(Key key) {
        return st.get(key);
    }

    public boolean contains(Key key) {
        return st.get(key) != null;
    }

    public void delete(Key key) {
        st.delete(key);
    }

    public boolean isEmpty() {
        return st.size() == 0;
    }

    public int size() {
        return st.size();
    }

    public Iterable<Key> keys() {
        return st.keys();
    }
}
