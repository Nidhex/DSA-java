
package Stack;
import java.util.*;

public class PushEleAtBottomRecursion {

    static void pushAtBottom(Stack<Integer> st, int ele) {

        // Remove the top element
        int top = st.pop();

        // Base case
        if (st.size() == 0) {
            st.push(ele);
            st.push(top);
            return;
        }

        // Recursive call
        pushAtBottom(st, ele);

        // Restore the removed element
        st.push(top);
    }

    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();

        st.push(10);  // bottom
        st.push(20);
        st.push(30);
        st.push(40);  // top

        int ele = 50;

        pushAtBottom(st, ele);

        System.out.println(st);


    }
}
