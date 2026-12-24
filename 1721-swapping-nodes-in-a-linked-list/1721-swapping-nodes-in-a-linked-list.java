class Solution {
    public ListNode swapNodes(ListNode head, int k) {
        ListNode first = head;
        for (int i = 1; i < k; i++) {
            first = first.next;
        }

        ListNode curr = first;
        ListNode sec = head;
        while (curr.next != null) {
            curr = curr.next;
            sec = sec.next;
        }

        int temp = first.val;
        first.val = sec.val;
        sec.val = temp;

        return head;
    }
}