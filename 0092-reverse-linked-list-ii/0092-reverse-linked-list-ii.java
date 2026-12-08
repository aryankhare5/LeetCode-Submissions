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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dum = new ListNode(0);
        dum.next = head;

        ListNode temp = dum;

        for(int i=1; i<left; i++){
            temp = temp.next;
        }

        ListNode curr = temp.next;
        ListNode next = null;

        
        for(int i = 0; i < right-left; i++){
            next = curr.next;
            curr.next = next.next;
            next.next = temp.next;
            temp.next = next;
        }

        return dum.next;
    }
}