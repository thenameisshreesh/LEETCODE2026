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
    
    }
}