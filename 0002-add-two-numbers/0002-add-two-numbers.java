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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {


    ListNode resuNode=new ListNode(0),dum=resuNode;

    int sum=0,c=0;
    int node=0;

    while (l1!=null || l2!=null ||c!=0) {
        
        int a=(l1!=null) ? l1.val:0;
        int b=(l2!=null) ? l2.val:0;

        sum=a+b+c;

        c=sum/10;
        node=sum%10;

        ListNode tmp=new ListNode(node);
        dum.next=tmp;
        dum=dum.next;

        if(l1!=null)
            l1=l1.next;

        if(l2!=null)
            l2=l2.next;

        


    }

    return resuNode.next;


   }
}