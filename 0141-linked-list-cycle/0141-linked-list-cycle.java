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
    public boolean hasCycle(ListNode head) {
        

        ListNode slw,fs;

        slw=fs=head;

        while(fs!=null && fs.next!=null)
        {
            
            


            slw=slw.next;
            fs=fs.next.next;


            if(fs==slw)
                return true;

        }

        return false;

    }
}