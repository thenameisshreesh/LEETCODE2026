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
    public ListNode reverseKGroup(ListNode head, int k) {
        

        //attach current part

        int cnt=0;
        ListNode tmp=head;

        while (cnt<k) {
            
            if(tmp==null)
                return head;

            tmp=tmp.next;
            cnt++;


        }

        //call recursive and get previous node


        ListNode previous=reverseKGroup(tmp, k);


        //reverse k part 

        tmp=head;
        cnt=0;

        while (cnt<k) {

            ListNode nxt=tmp.next;
            tmp.next=previous;
            previous=tmp;
            tmp=nxt;
            
            cnt++;

        }

        return previous;





    }
}