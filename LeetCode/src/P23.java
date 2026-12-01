import java.util.PriorityQueue;

public class P23 {

    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length == 0){
            return null;
        }
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode node : lists) {
            if (node != null) {
                pq.add(node);
            }
        }
        if(pq.isEmpty()){
            return null;
        }
        ListNode ans = pq.poll();
        ListNode tail = ans;
        if(ans.next != null){
            pq.add(ans.next);
        }
        while(!pq.isEmpty()){
            ListNode node = pq.poll();
            tail.next = node;
            tail = node;
            if(node.next != null){
                pq.add(node.next);
            }
        }
        return ans;
    }
}
