package Stack;

import java.util.*;

public class StockSpanProblem {

    static class Pair {
        int val;
        int idx;

        Pair(int val, int idx) {
            this.val = val;
            this.idx = idx;
        }
    }

    public static ArrayList<Integer> calculateSpan(int[] arr) {

        int n = arr.length;
        int[] span = new int[n];

        Stack<Pair> st = new Stack<>();

        for (int i = 0; i < n; i++) {

            while (st.size() > 0 && st.peek().val <= arr[i]) {
                st.pop();
            }

            if (st.size() == 0) {
                span[i] = i + 1;
            } else {
                span[i] = i - st.peek().idx;
            }

            st.push(new Pair(arr[i], i));
        }

        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            ans.add(span[i]);
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] arr = {100, 80, 60, 70, 60, 75, 85};

        ArrayList<Integer> ans = calculateSpan(arr);

        System.out.println("Stock Span: " + ans);
    }
}