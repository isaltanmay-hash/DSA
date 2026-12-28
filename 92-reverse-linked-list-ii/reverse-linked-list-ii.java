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
        if(head.next==null)return head;
        ArrayList<ListNode> al=new ArrayList<>();
        for(ListNode temp=head;temp!=null;temp=temp.next){
            al.add(temp);
        }
        left=left-1;
        right=right-1;
        while(left<right){
            ListNode temp=al.get(left);
            al.set(left,al.get(right));
            al.set(right,temp);

            left++;
            right--;
        }
        for(int i=0;i<al.size()-1;i++){
            al.get(i).next=al.get(i+1);
        }
        al.get(al.size()-2).next=al.get(al.size()-1);
        al.get(al.size()-1).next=null;
        return al.get(0);
    }
}