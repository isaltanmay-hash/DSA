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
        if(head==null)return head;
        ListNode temp=head;
        ArrayList<ListNode> al=new ArrayList<>();
        while(temp!=null){
            al.add(temp);
            temp=temp.next;
        }
        int size=al.size();
        for(int i=size-1;i>=1;i--){
            al.get(i).next=al.get(i-1);
        }
        al.get(0).next=null;
        return al.get(size-1);
    }
}