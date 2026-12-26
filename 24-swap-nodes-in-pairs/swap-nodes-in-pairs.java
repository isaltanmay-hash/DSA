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
    public ListNode swapPairs(ListNode head) {
        if(head==null || head.next==null)return head;
        ArrayList<ListNode> al=new ArrayList<>();
        while(head!=null){
            al.add(head);
            head=head.next;
        }
        if(al.size()%2==0){
            for(int i=0;i<al.size();i+=2){   
                ListNode temp=al.get(i);
                al.set(i,al.get(i+1));
                al.set(i+1,temp);
            }
            int i=0;
            while(i<al.size()-1){
                ListNode t=al.get(i);
                t.next=al.get(i+1);
                i++;
            }
            al.get(al.size()-1).next=null;
        }
        else{
            for(int i=0;i<al.size()-1;i+=2){   
                ListNode temp=al.get(i);
                al.set(i,al.get(i+1));
                al.set(i+1,temp);
            }

            int i=0;
            while(i<al.size()-1){
                ListNode t=al.get(i);
                t.next=al.get(i+1);
                i++;
            }
            al.get(al.size()-1).next=null;     
        }
        return al.get(0);
    }
}