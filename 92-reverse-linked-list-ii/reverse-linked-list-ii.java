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
        ListNode dummy=new ListNode(-1);
        dummy.next=head;
        ListNode temp=dummy;
        
        for(int i=0;i<left-1;i++){
            temp=temp.next;
        }
        ListNode tail1=temp;
        ListNode head2=temp.next;
        
        temp=dummy;
        for(int i=0;i<right;i++){
            temp=temp.next;
        }
        ListNode tail2=temp;
        ListNode head3=temp.next;
        tail2.next=null;

        reverse(head2);
        tail1.next=tail2;
        head2.next=head3;
        return dummy.next;
    }
    static void reverse(ListNode head){
        ListNode pre=null;
        ListNode curr=head;
        ListNode forw=null;

        while(curr!=null){
            forw=curr.next;
            curr.next=pre;
            pre=curr;
            curr=forw;
        }
    }
}