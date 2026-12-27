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
        ArrayList<ListNode> al=new ArrayList<>();
        for(ListNode temp=head;temp!=null;temp=temp.next){
            al.add(temp);
        }
        for(int i=0;i<(al.size()-1)/2;i++){
            al.get(i).next=al.get(al.size()-i-1);
            al.get(al.size()-i-1).next=al.get(i+1);
        }
        al.get(al.size()/2).next=null;
    }
}