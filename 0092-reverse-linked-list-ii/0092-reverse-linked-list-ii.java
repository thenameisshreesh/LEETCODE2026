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
        
        ListNode res=head,dum=new ListNode(0);
        ListNode prev=dum,cur,nxt=null;

        dum.next=head;
      

        for(int i=1;i<left;i++)
        {

           prev=prev.next;
        }

        cur=prev.next;

        for(int i=0;i<right-left;i++)
        {

            nxt=cur.next;
            cur.next=nxt.next;
            nxt.next=prev.next;
            prev.next=nxt;


        }

        return dum.next;


    }
    
}