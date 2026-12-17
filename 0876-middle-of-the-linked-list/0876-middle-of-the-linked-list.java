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
    public ListNode middleNode(ListNode head) {
     
        ListNode tmp=head;
        int cnt=0;

        while (tmp!=null) {
            cnt++;
            tmp=tmp.next;
        }

        int i=0;
        tmp=head;

        if(cnt%2==0)
        {

            while (i!=cnt/2) {
                tmp=tmp.next;
                i++;
            }

            return tmp;

        }else
        {
            i=0;
            int mid=cnt/2;
          
            

            while(i<mid)
            {
                tmp=tmp.next;
                i++;
            }

            return tmp;

        }

        

    }
}