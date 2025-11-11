package CollectionAndLists;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListMore {
    public static void main(String[] args) {

        // Create a List of Strings using ArrayList implementation
        List<String> fruits = new ArrayList<>();

        // Add elements to the list
        fruits.add("Kiwi");
        fruits.add("Papaya");
        fruits.add("Mango");
        fruits.add("Guava");

        // --- Using traditional for loop ---
        // Access elements using index positions
        // fruits.size() gives the total number of elements in the list
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println("fruits is: " + fruits.get(i));
        }

        // --- Using enhanced for-each loop ---
        // Simpler way to iterate through all elements in a collection
        for (String fruit : fruits) {
            System.out.println("for each fruit " + fruit);
        }

        // --- Using Iterator ---
        // Iterator allows traversing the list element by element
        // It is especially useful when you need to remove elements during iteration
        Iterator<String> fe = fruits.iterator();

        // hasNext() checks if there’s another element in the list
        // next() returns the next element
        while (fe.hasNext()) {
            System.out.println("iterator: " + fe.next());
        }

        // --- Using subList() ---
        // subList(fromIndex, toIndex) → returns a view of the portion of the list
        // Here, elements from index 1 (inclusive) to 2 (exclusive) are taken
        // That means it will only include the element at index 1
        List<String> smallList = fruits.subList(1, 2);

        // Print the sublist
        // Output: [Papaya]
        System.out.println(smallList);
    }
}
