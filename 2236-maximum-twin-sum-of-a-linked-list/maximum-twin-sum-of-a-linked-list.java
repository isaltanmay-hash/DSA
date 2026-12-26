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
    public int pairSum(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        // Find middle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse second half
        ListNode rev = reverse(slow);

        int Gmax = Integer.MIN_VALUE;

        slow = head;

        // Calculate maximum twin sum
        while (rev != null) {
            Gmax = Math.max(Gmax, slow.val + rev.val);
            rev = rev.next;
            slow = slow.next;
        }

        return Gmax;
    }

    static ListNode reverse(ListNode head) {
        ListNode cur = head;
        ListNode prev = null;
        ListNode forw = null;

        while (cur != null) {
            forw = cur.next;
            cur.next = prev;
            prev = cur;
            cur = forw;
        }

        return prev;
    }

}