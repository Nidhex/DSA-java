package Stack;

import java.util.Stack;

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}

public class RemoveNodesFromLinkedlist {

    public ListNode removeNodes(ListNode head) {

        Stack<ListNode> st = new Stack<>();

        ListNode temp = head;

        // Traverse the linked list
        while (temp != null) {

            while (!st.isEmpty() && st.peek().val < temp.val) {
                st.pop();
            }

            st.push(temp);

            temp = temp.next;
        }

        // Rebuild the linked list
        temp = null;

        while (!st.isEmpty()) {

            ListNode top = st.pop();

            top.next = temp;

            temp = top;
        }

        return temp;
    }
}