package CollectionAndLists;

import java.util.ArrayList;
import java.util.List;

public class LearnLists {
    public static void main(String[] args) {

        // Traditional array declaration (fixed size of 10)
        // int a[] = new int[10];

        // Creating a dynamic list of Integer type using ArrayList
        List<Integer> list = new ArrayList<>();

        // You could also create another list like this:
        // List<Integer> list2 = new ArrayList<>();

        // Adding elements to the list
        list.add(10);
        list.add(20);
        list.add(1);

        // Printing the list
        // Output: [10, 20, 1]
        System.out.println(list);

        // Accessing element at index 0
        // Output: 10
        System.out.println(list.get(0));

        // Getting index of element 100
        // Since 100 is not present, it will return -1
        System.out.println(list.indexOf(100));

        // --- Uncomment below lines to experiment further ---

        // Replace element at index 1 with 200
        // list.set(1, 200);  // List becomes [10, 200, 1]

        // Add element 1000 at index 2 (shifts current element at that index to the right)
        // list.add(2, 1000); // List becomes [10, 200, 1000, 1]

        // Remove the first occurrence of value '1' (not index 1)
        // list.remove(Integer.valueOf(1)); // Removes the element '1'

        // Print the modified list
        // System.out.println(list);

        // --- Second List Example ---
        // list2.add(1);
        // list2.add(2);
        // list2.add(3);

        // Returns number of elements in list
        // System.out.println(list.size());

        // Checks if the list contains the element '20'
        // System.out.println(list.contains(20));

        // Removes element '1' (by value)
        // list.remove(Integer.valueOf(1));

        // Adds all elements of list2 into list
        // list.addAll(list2);

        // Removes all elements from list that are also in list2
        // list.removeAll(list2);

        // Retains only elements that are common between list and list2
        // list.retainAll(list2);

        // Clears all elements from the list (list becomes empty)
        // list.clear();

        // Converts the list to an Object array
        // Object a[] = list.toArray();

        // Iterate through the array and print each element
        // for (Object e : a) {
        //     Integer temp = (Integer) e; // Type casting Object to Integer
        //     System.out.println(e);
        // }

        // Finally, print the list after all operations
        // System.out.println(list);
    }
}
