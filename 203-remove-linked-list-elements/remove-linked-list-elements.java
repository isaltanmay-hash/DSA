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
    public ListNode removeElements(ListNode head, int val) {
        if(head==null)return head;
        ListNode Dummy=new ListNode(-1);
        ListNode k=Dummy;
        ListNode t=head;
        while(t!=null){
            if(t.val!=val){
                k.next=t;
                k=t;
                t=t.next;
            }
            else{
                t=t.next;
            }
        }
        k.next=t;
        return Dummy.next;
        
    }
}