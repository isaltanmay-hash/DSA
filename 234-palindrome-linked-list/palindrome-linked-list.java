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
    public boolean isPalindrome(ListNode head) {
        ArrayList<Integer> al= new ArrayList<>();
        ListNode temp=head;
        while(temp!=null){
            al.add(temp.val);
            temp=temp.next;
        }
        int i=0,j=al.size()-1;
        while(i<j){
            if(al.get(i).equals(al.get(j))){  //al.get(i).equals(al.get(j))  better option
                i++;
                j--;
            }
            else{
                return false;
            }
        }
        return true;
    }
}