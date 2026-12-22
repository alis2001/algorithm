/******************************************************************************
 *  Compilation:  javac-algs4 DeDup.java
 *  Execution:    java-algs4 DeDup < tinyTale.txt
 *
 *  Dedup filter from Algorithms 4e, p. 490.
 *  Prints each input string only the first time it appears.
 *
 ******************************************************************************/

import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;

public class DeDup {
    public static void main(String[] args) {
        HashSET<String> set;
        set = new HashSET<String>();
        while (!StdIn.isEmpty()) {
            String key = StdIn.readString();
            if (!set.contains(key)) {
                set.add(key);
                StdOut.println(key);
            }
        }
    }
}
