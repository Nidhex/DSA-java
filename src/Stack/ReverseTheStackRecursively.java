package Stack;
import  java.util.*;
public class ReverseTheStackRecursively {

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
    private static  void reverse(Stack<Integer> st){
        if(st.size()<=1) return;
        int top = st.pop();
        reverse(st);
        pushAtBottom(st,top);
    }
    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();

        st.push(10);  // bottom
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(st);// top
        int ele = 50;
        pushAtBottom(st, ele);
        System.out.println(st);
        reverse(st);
        System.out.println(st);
        
    }
}
