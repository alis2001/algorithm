/******************************************************************************
 *  Compilation:  javac-algs4 MaxPQ.java
 *  Execution:    java-algs4 MaxPQ
 *
 *  Algorithm 2.6 — heap-based priority queue (Algorithms 4e),
 *  plus Comparator support from §2.5.
 *
 ******************************************************************************/

import java.util.Comparator;

import edu.princeton.cs.algs4.StdOut;

public class MaxPQ<Key extends Comparable<Key>> {
    private Key[] pq;   // heap-ordered complete binary tree
    private int N = 0;  // in pq[1..N] with pq[0] unused
    private Comparator<Key> comparator;  // null → use natural order

    public MaxPQ(int maxN) {
        pq = (Key[]) new Comparable[maxN + 1];
    }

    public MaxPQ(int maxN, Comparator<Key> comparator) {
        this.comparator = comparator;
        pq = (Key[]) new Comparable[maxN + 1];
    }

    public boolean isEmpty() { return N == 0; }
    public int size()        { return N; }

    public void insert(Key v) {
        pq[++N] = v;
        swim(N);
    }

    public Key delMax() {
        Key max = pq[1];          // Retrieve max key from top.
        exch(1, N--);             // Exchange with last item.
        pq[N + 1] = null;         // Avoid loitering.
        sink(1);                  // Restore heap property.
        return max;
    }

    private boolean less(int i, int j) {
        if (comparator == null)
            return pq[i].compareTo(pq[j]) < 0;
        else
            return comparator.compare(pq[i], pq[j]) < 0;
    }

    private void exch(int i, int j) {
        Key t = pq[i]; pq[i] = pq[j]; pq[j] = t;
    }

    private void swim(int k) {
        while (k > 1 && less(k / 2, k)) {
            exch(k / 2, k);
            k = k / 2;
        }
    }

    private void sink(int k) {
        while (2 * k <= N) {
            int j = 2 * k;
            if (j < N && less(j, j + 1)) j++;
            if (!less(k, j)) break;
            exch(k, j);
            k = j;
        }
    }

    public static void main(String[] args) {
        MaxPQ<String> pq = new MaxPQ<String>(20);
        pq.insert("P");
        pq.insert("Q");
        pq.insert("E");
        StdOut.println(pq.delMax()); // Q
        pq.insert("X");
        pq.insert("A");
        pq.insert("M");
        StdOut.println(pq.delMax()); // X
        pq.insert("P");
        pq.insert("L");
        pq.insert("E");
        StdOut.println(pq.delMax()); // P
    }
}
