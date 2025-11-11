package collectionQueueAndSet;

import java.util.LinkedList;
import java.util.Queue;

public class LearnQueue {
    public static void main(String[] args) {

        // Queue Interface Example using LinkedList implementation
        // A Queue follows FIFO (First In, First Out) order
        // Elements are added at the rear (offer) and removed from the front (poll)
        Queue<Integer> q = new LinkedList<>();

        // --- Adding elements to the queue ---
        // offer() adds elements to the tail (end) of the queue
        q.offer(10);
        q.offer(20);
        q.offer(30);
        q.offer(40);

        // Print the queue
        // Output: [10, 20, 30, 40]
        System.out.println(q);

        // --- Removing elements from the queue ---
        // poll() removes and returns the head (front) element of the queue
        // If the queue is empty, poll() returns null (does not throw an exception)
        while (!q.isEmpty()) {
            // Prints elements one by one and removes them from the queue
            System.out.println(q.poll());
        }

        // After the loop, queue is empty
        // So q.poll() will return null (since nothing left to remove)
        System.out.println(q.poll());

        // --- Uncomment below lines to explore more queue methods ---

        // Removes and returns the front element (same as above)
        // System.out.println(q.poll());

        // Prints the current queue (should be empty at this point)
        // System.out.println(q);

        // peek() returns the front element without removing it
        // Returns null if the queue is empty
        // System.out.println(q.peek());

        // Prints the queue again to show that peek() doesn’t remove anything
        // System.out.println(q);
    }
}
