
package Stack;

import java.util.*;

public class ReverseTheStack {

    static void reverse(Stack<Integer> st) {

        int n = st.size();
        int[] arr = new int[n];

        int i = 0;

        while (st.size() > 0) {
            arr[i] = st.pop();
            i++;
        }

        i = 0;

        while (i < n) {
            st.push(arr[i]);
            i++;
        }
    }

    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();

        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);

        reverse(st);
        System.out.println(st.size());
        System.out.println(st);
    }
}
