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
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) return head;
        
        ListNode d1 = new ListNode(-1); // Dummy head for odd-indexed nodes
        ListNode d2 = new ListNode(-1); // Dummy head for even-indexed nodes
        ListNode t1 = d1; 
        ListNode t2 = d2; 
        ListNode t = head;
        
        while (t != null) {
            // Attach current node to odd list and advance t1
            t1.next = t;
            t1 = t1.next;
            
            // Attach next node to even list and advance t2
            t2.next = t.next;
            t2 = t2.next;
            
            // Stop if we reached the end of the list
            if (t.next == null) break;
            
            // Move t two steps forward
            t = t.next.next;
        }
        
        // Connect the end of the odd list to the start of the even list
        t1.next = d2.next;
        
        return d1.next;
    }
}
