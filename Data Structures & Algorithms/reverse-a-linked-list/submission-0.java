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
    public ListNode reverseList(ListNode head) {
        if(head == null) {
            return head;
        }
        ListNode result = new ListNode(head.val);
        head = head.next;
        while(head != null) {
            ListNode temp = new ListNode(head.val, result);
            result = temp;
            head = head.next;
        }
        return result;
    }
}
