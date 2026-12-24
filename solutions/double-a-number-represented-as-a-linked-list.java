import java.util.List;
import java.util.ArrayList;

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}


class Solution {
    public ListNode doubleIt(ListNode head) {
        if (head.val == 0) return head;
        List<Integer> num = new ArrayList<>();
        ListNode dummy = head;

        while (dummy != null) {
            num.add(dummy.val);
            dummy = dummy.next;
        }

        ListNode prev = null;
        ListNode curr = null;
        int carry = 0;

        for (int i = num.size() - 1; i >= 0; i--) {
            int d = (num.get(i) * 2) + carry;
            curr = new ListNode(d % 10, prev);
            carry = d / 10;
            prev = curr;
        }
        
        if (carry > 0) {
            curr = new ListNode(carry, prev);
        }

        return curr;
    }
}
