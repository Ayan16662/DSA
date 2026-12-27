/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode small = new ListNode (0);
        ListNode large = new ListNode (0);
        ListNode S = small;
        ListNode L = large;
        while(head!=null){
            if(head.val<x){
                S.next = head;
                S = S.next;
            }
            else {
                L.next = head;
                L = L.next;
            }
            head = head.next;
        }
            L.next = null;
            S.next = large.next;
        
        return small.next;
        
    }
}