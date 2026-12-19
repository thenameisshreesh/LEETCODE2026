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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        
        ListNode h1=list1,h2=list2;
        ListNode res=new ListNode(0);

        ListNode f=res;

        while (h1!=null && h2!=null) {
            
            if(h1.val<=h2.val)
            {

               

                
                res.next=h1;
                h1=h1.next;

            }else
            {

                res.next=h2;
                h2=h2.next;

            }

            res=res.next;


        }


        if(h2==null)
            res.next=h1;
        else
            res.next=h2;

        return f.next;


    }
}