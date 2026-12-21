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
    /*public boolean isPalindrome(ListNode head) {
    
        ArrayList<Integer> ll=new ArrayList<>();

        ArrayList<Integer> r=new ArrayList<>();

        ListNode cur=head;

        while (cur!=null) {
            
            ll.add(cur.val);
            cur=cur.next;

        }


        for(int i=0;i<ll.size();i++)
        {

            r.add(ll.get(i));

        }

        int j=0;

        for(int i=ll.size()-1;i>=0;i--,j++)
        {

            if(ll.get(j)==r.get(i))
                continue;
            else
                return false;

        }


        return true;
    
    }*/


    //standard approach!

    public boolean isPalindrome(ListNode head) {


        ListNode slw=head;
        ListNode fs=head;
        ListNode prev=null;

        while(fs!=null && fs.next!=null)
        {

            
            slw=slw.next;
            fs=fs.next.next;


        }

        ListNode curr=slw;

        while (curr!=null) {
            
            ListNode nxt=curr.next;
            curr.next=prev;
            prev=curr;
            curr=nxt;

        }

        ListNode sec=prev;
        ListNode fir=head;

        while (sec!=null) {
            
            if(fir.val!=sec.val)
                return  false;
           

            fir=fir.next;
            sec=sec.next;

        }


        return true;
    }
}