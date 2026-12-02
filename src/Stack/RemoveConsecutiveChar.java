package Stack;
import  java.util.*;
public class RemoveConsecutiveChar {
    public  static String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (st.isEmpty() || st.peek() != ch) {
                st.push(ch);
            }
        }
        StringBuilder ans = new StringBuilder();

        while (!st.isEmpty()){
            ans.append(st.pop());
        }
        return  ans.reverse().toString();
    }

    static void main() {
        String s = "aaabbcccdaa";
        String result = removeDuplicates(s);

        System.out.println("Original String: " + s);
        System.out.println("After Removing Consecutive Characters: " + result);

    }
}
