/******************************************************************************
 *  Compilation:  javac-algs4 BlackFilter.java
 *  Execution:    java-algs4 BlackFilter list.txt < tinyTale.txt
 *
 *  Blacklist filter from Algorithms 4e, p. 491.
 *  Prints input strings that do not appear in the blacklist file.
 *
 ******************************************************************************/

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;

public class BlackFilter {
    public static void main(String[] args) {
        HashSET<String> set;
        set = new HashSET<String>();
        In in = new In(args[0]);
        while (!in.isEmpty())
            set.add(in.readString());
        while (!StdIn.isEmpty()) {
            String word = StdIn.readString();
            if (!set.contains(word))
                StdOut.println(word);
        }
    }
}
