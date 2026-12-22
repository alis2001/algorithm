/******************************************************************************
 *  Compilation:  javac HashSET.java
 *
 *  Unordered set: symbol table with the values ignored (Algorithms 4e, §3.5).
 *  HashSET is the name used by DeDup, WhiteFilter, and BlackFilter.
 *
 ******************************************************************************/

public class HashSET<Key> {
    private LinearProbingHashST<Key, Boolean> set;

    public HashSET() {
        set = new LinearProbingHashST<Key, Boolean>();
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
        return set.contains(key);
    }

    public boolean isEmpty() {
        return set.isEmpty();
    }

    public int size() {
        return set.size();
    }

    public String toString() {
        StringBuilder s = new StringBuilder();
        for (Key key : set.keys())
            s.append(key).append(" ");
        return s.toString();
    }
}
