package Stack;
import  java.util.*;
public class BasisSTLOfStacks {
    static void main() {
        Stack<String> st = new Stack<>();
        System.out.println(st.isEmpty());
        st.push("kushi");
        st.push("veer");
        st.push("isha");
        st.push("ramash");
        st.push("prayas");
        System.out.println(st.size());
        System.out.println(st);
        st.pop();
        System.out.print(st.size());
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println(st.pop()); //it  returns the topmost ele and then rempove it;



    }
}
