/******************************************************************************
 *  Compilation:  javac-algs4 WhiteFilter.java
 *  Execution:    java-algs4 WhiteFilter list.txt < tinyTale.txt
 *
 *  Whitelist filter from Algorithms 4e, p. 491.
 *  Prints input strings that appear in the whitelist file.
 *
 ******************************************************************************/

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;

public class WhiteFilter {
    public static void main(String[] args) {
        HashSET<String> set;
        set = new HashSET<String>();
        In in = new In(args[0]);
        while (!in.isEmpty())
            set.add(in.readString());
        while (!StdIn.isEmpty()) {
            String word = StdIn.readString();
            if (set.contains(word))
                StdOut.println(word);
        }
    }
}
