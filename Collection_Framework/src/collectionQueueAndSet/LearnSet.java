package collectionQueueAndSet;

import java.util.Set;
import java.util.TreeSet;

public class LearnSet {
    public static void main(String[] args) {

        /*
         * Set Interface
         * ----------------
         * A Set is a collection that:
         * - Does NOT allow duplicate elements.
         * - Does NOT maintain insertion order (except LinkedHashSet).
         * - Can be implemented in different ways:
         *      1. HashSet       → unordered, fastest (O(1) average)
         *      2. LinkedHashSet → ordered (insertion order), slower (O(n))
         *      3. TreeSet       → sorted (ascending order), uses TreeMap internally (O(log n))
         */

        // ----------------------------------------------------------------------
        // HashSet Example  (Unordered, allows one null, fastest)
        // ----------------------------------------------------------------------
        /*
        Set<String> set = new HashSet<>();

        // Adding elements
        set.add("Java");
        set.add("Spring");
        set.add("Boot");
        set.add("Java"); // duplicate ignored automatically
        set.add(null);   // HashSet allows one null element

        System.out.println("HashSet: " + set);
        // Output Example (unordered): [null, Spring, Java, Boot]
        */


        // ----------------------------------------------------------------------
        // LinkedHashSet Example  (Maintains insertion order)
        // ----------------------------------------------------------------------
        /*
        Set<String> set = new LinkedHashSet<>();

        set.add("Java");
        set.add("Spring");
        set.add("Boot");
        set.add("Java"); // duplicate ignored

        System.out.println("LinkedHashSet: " + set);
        // Output (in insertion order): [Java, Spring, Boot]
        */


        // ----------------------------------------------------------------------
        // TreeSet Example  (Sorted order, does NOT allow null)
        // ----------------------------------------------------------------------

        Set<String> set = new TreeSet<>();

        // Adds elements (automatically sorted alphabetically)
        set.add("Spring");
        set.add("Boot");
        set.add("Java");

        // set.add(null);  // Throws NullPointerException because TreeSet uses natural ordering

        // Output will be sorted (alphabetically for Strings)
        System.out.println("TreeSet: " + set);
        // Output: [Boot, Java, Spring]
    }
}
