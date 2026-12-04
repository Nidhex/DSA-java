
package Queues;

import java.util.*;

public class WinnerOfCircularGame {

    public int findTheWinner(int n, int k) {

        Queue<Integer> q = new LinkedList<>();

        // Step 1: Insert all players into the queue
        for (int i = 1; i <= n; i++) {
            q.add(i);
        }

        // Step 2: Eliminate players until one remains
        while (q.size() > 1) {

            // Move k-1 players to the back
            for (int i = 1; i < k; i++) {
                q.add(q.remove());
            }

            // Remove the kth player
            q.remove();
        }

        // Step 3: Return the last remaining player
        return q.peek();
    }

    public static void main(String[] args) {

        WinnerOfCircularGame obj = new WinnerOfCircularGame();

        int n = 5;
        int k = 2;

        int winner = obj.findTheWinner(n, k);

        System.out.println("The winner is: " + winner);
    }
}
