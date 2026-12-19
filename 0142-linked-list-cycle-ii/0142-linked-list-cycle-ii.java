/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
     
        
        ListNode fs,slw;
        fs=slw=head;

        boolean isCyc=false;

        while (fs!=null && fs.next!=null) {
            
            slw=slw.next;
            fs=fs.next.next;

            if(fs==slw)
            {

                isCyc=true;
                break;

            }


        }

        if(!isCyc)
            return null;

        slw=head;

        while (fs!=slw) {
            
            slw=slw.next;
            fs=fs.next;

        }

        return slw;


    }
}