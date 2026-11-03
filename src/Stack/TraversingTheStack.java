package Stack;
import  java.util.*;
public class TraversingTheStack {
    static void main() {
        Stack<Integer> st = new Stack<>();
        Stack<Integer> st2 = new Stack<>();

        st.push(10);
        st.push(40);
        st.push(-2);
        st.push(30);
        st.push(50);

        // First loop: Traversal
        while (st.size() > 0) {
            int top = st.pop();
            System.out.println(top);
            st2.push(top);
        }
        // Second loop: Restore original stack
        while (st2.size() > 0) {
            st.push(st2.pop());
        }
        // Original stack is preserved
        System.out.println("Original Stack: " + st);
    }
}

