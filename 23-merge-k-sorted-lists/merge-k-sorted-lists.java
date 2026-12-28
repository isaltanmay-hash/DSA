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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length==0)return null;
        if(lists.length==1)return lists[0];
        for(int i=1;i<lists.length;i++){
            lists[0]=merge(lists[0],lists[i]);
        }
        return lists[0];
    }
    static ListNode merge(ListNode head1,ListNode head2){
        ListNode t1=head1;
        ListNode t2=head2;
        if(head1==null)return head2;
        if(head2==null)return head1;
        ListNode dummy=new ListNode(-1);
        ListNode k=dummy;

        while(t1!=null && t2!=null){
            if(t1.val<t2.val){
                k.next=t1;
                k=k.next;
                t1=t1.next;
            }else{
                k.next=t2;
                k=k.next;
                t2=t2.next;
            }
            if(t1==null)k.next=t2;
            else{
                k.next=t1;
            }
        }
        return dummy.next;
    }
}