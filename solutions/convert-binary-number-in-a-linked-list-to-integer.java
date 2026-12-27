class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Solution {
    public int getDecimalValue(ListNode head) {
        ListNode dummy = head;
        int len = -1;
        int result = 0;

        while (dummy != null) {
            len++;
            dummy = dummy.next;
        }

        dummy = head;

        while (dummy != null) {
            result += dummy.val * (int) Math.pow(2, len);
            len--;
            dummy = dummy.next;
        }

        return result;
    }
}
