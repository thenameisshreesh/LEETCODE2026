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


   //TLE
   /*

   public ListNode rotateRight(ListNode head, int k) {
    

        if(head==null)
            return null;


        if(head.next==null)
            return head;

        ListNode tmp=head,prev,dum=new ListNode(0),newH=null;

        dum.next=head;
        prev=dum;

        int ror=k;

        while (ror!=0) {
            
            while (tmp.next!=null) {
                
                prev=tmp;

                tmp=tmp.next;

            }

            tmp.next=head;
            prev.next=null;
            newH=tmp;
            head=newH;

            ror--;
        }

        return head;


    }*/

    //o(n^2)


    /*public ListNode rotateRight(ListNode head, int k) {
    

        if(head==null)
            return null;

        if(head.next==null)
            return head;

        ListNode tmp=head,prev,newH=null;

      
        prev=new ListNode(0);
        
        int len=0;

        while (tmp!=null) {
            
            tmp=tmp.next;
            len++;
        }
    
        tmp=head;
        prev.next=tmp;

        int ror=k%len;

        while (ror!=0) {
            
            while (tmp.next!=null) {
                
                prev=tmp;

                tmp=tmp.next;

            }

            tmp.next=head;
            prev.next=null;
            newH=tmp;
            head=newH;

            ror--;
        }

        return head;


    }*/


    //optimal

    public ListNode rotateRight(ListNode head, int k) {

        if(head==null)
            return null;

        if(head.next==null)
            return head;



        ListNode tmp=head,prev=new ListNode(0);

        prev.next=tmp;
        int len=0;

        while (tmp!=null) {
            prev=tmp;
            tmp=tmp.next;
            len++;
        }

        prev.next=head;
        

        tmp=head;
        k=k%len;

        int newLL=len-k;

        for(int i=1;i<=newLL;i++)
        {
            prev=tmp;
            tmp=tmp.next;
        }

        prev.next=null;
        

        return tmp;

    }


}