/******************************************************************************
 *  Compilation:  javac SET.java
 *
 *  Ordered set: symbol table with the values ignored (Algorithms 4e, §3.5).
 *  Client code uses the name SET for ordered sets.
 *
 ******************************************************************************/

import java.util.Iterator;
import java.util.NoSuchElementException;

public class SET<Key extends Comparable<Key>> implements Iterable<Key> {
    private BST<Key, Boolean> set;

    public SET() {
        set = new BST<Key, Boolean>();
    }

    public void add(Key key) {
        if (key == null) throw new IllegalArgumentException("called add() with null key");
        set.put(key, true);
    }

    public void delete(Key key) {
        if (key == null) throw new IllegalArgumentException("called delete() with null key");
        set.delete(key);
    }

    public boolean contains(Key key) {
        if (key == null) throw new IllegalArgumentException("called contains() with null key");
        return set.get(key) != null;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public int size() {
        return set.size();
    }

    public Key min() {
        if (isEmpty()) throw new NoSuchElementException("called min() with empty set");
        return set.min();
    }

    public Key max() {
        if (isEmpty()) throw new NoSuchElementException("called max() with empty set");
        return set.max();
    }

    public String toString() {
        StringBuilder s = new StringBuilder();
        for (Key key : this)
            s.append(key).append(" ");
        return s.toString();
    }

    public Iterator<Key> iterator() {
        return set.keys().iterator();
    }
}
