
package Queues;

import java.util.*;

public class ReverseQueue {

    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);

        ReverseQueue obj = new ReverseQueue();

        obj.reverseQueue(q);

        System.out.println(q);
    }

    public void reverseQueue(Queue<Integer> q) {

        Stack<Integer> st = new Stack<>();

        // Step 1: Move all Queue elements into Stack
        while (q.size() > 0) {
            st.push(q.remove());
        }

        // Step 2: Move all Stack elements back into Queue
        while (st.size() > 0) {
            q.add(st.pop());
        }
    }
}
