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
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) return;

        // 1. Find the middle of the list
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 2. Reverse the second half and sever the connection
        ListNode rev = reverse(slow.next);
        slow.next = null; // Prevents a cycle!

        // 3. Merge the two halves
        ListNode dummy = new ListNode(-1);
        ListNode k = dummy;
        ListNode t1 = head;
        ListNode t2 = rev;

        while (t2 != null) {
            k.next = t1;
            k = t1;
            t1 = t1.next;

            k.next = t2;
            k = t2;
            t2 = t2.next;
        }

        // 4. Attach the remaining middle node if the list had an odd length
        if (t1 != null) {
            k.next = t1;
        }
    }

    public static ListNode reverse(ListNode head) {
        ListNode p = null;
        ListNode cur = head;
        while (cur != null) {
            ListNode f = cur.next;
            cur.next = p;
            p = cur;
            cur = f;
        }
        return p;
    }
}
