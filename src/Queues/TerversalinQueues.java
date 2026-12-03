
package Queues;

import java.util.*;

public class TerversalinQueues {

    // 1. Traverse Queue
    static void traverse(Queue<Integer> q) {

        int n = q.size();

        for (int i = 1; i <= n; i++) {
            System.out.println(q.peek());
            q.add(q.remove());
        }
    }

    // 2. Display Queue
    private static void display(Queue<Integer> q) {

        int n = q.size();

        for (int i = 1; i <= n; i++) {
            System.out.print(q.peek() + " ");
            q.add(q.remove());
        }

        System.out.println();
    }

    // 3. Add element at a particular index
    private static void addAtIndex(Queue<Integer> q, int idx, int val) {

        int n = q.size();

        if (idx < 0 || idx > n) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        // Move first idx elements to rear
        for (int i = 1; i <= idx; i++) {
            q.add(q.remove());
        }

        // Insert new element
        q.add(val);

        // Restore remaining elements
        for (int i = 1; i <= n - idx; i++) {
            q.add(q.remove());
        }
    }

    // 4. Get element at a particular index
    private static int peek(Queue<Integer> q, int idx) {

        int n = q.size();

        if (idx < 0 || idx >= n) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        // Move first idx elements to rear
        for (int i = 1; i <= idx; i++) {
            q.add(q.remove());
        }

        // Get required element
        int ans = q.peek();

        // Restore original Queue
        for (int i = 1; i <= n - idx; i++) {
            q.add(q.remove());
        }

        return ans;
    }

    // 5. Remove element at a particular index
    private static int remove(Queue<Integer> q, int idx) {

        int n = q.size();

        if (idx < 0 || idx >= n) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        // Move first idx elements to rear
        for (int i = 1; i <= idx; i++) {
            q.add(q.remove());
        }

        // Remove required element
        int ans = q.remove();

        // Restore remaining elements
        for (int i = 1; i <= n - idx - 1; i++) {
            q.add(q.remove());
        }

        return ans;
    }

    // Main method
    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);

        System.out.println("Original Queue:");
        display(q);

        System.out.println("\nTraversing Queue:");
        traverse(q);

        System.out.println("\nAdding 60 at index 2:");
        addAtIndex(q, 2, 60);
        display(q);

        System.out.println("\nElement at index 2:");
        System.out.println(peek(q, 2));

        System.out.println("\nQueue after peek:");
        display(q);

        System.out.println("\nRemoving element at index 2:");
        System.out.println("Removed: " + remove(q, 2));

        System.out.println("\nQueue after remove:");
        display(q);
    }
}
