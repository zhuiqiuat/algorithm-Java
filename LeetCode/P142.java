import java.util.HashSet;
import java.util.Set;

public class P142 {

    class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public ListNode detectCycle(ListNode head) {
        Set<ListNode> st = new HashSet<>();
        while(head != null){
            if(st.contains(head)){
                return head;
            }
            st.add(head);
            head = head.next;
        }
        return null;
    }
}
