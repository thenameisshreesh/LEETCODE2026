/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    /*public Node copyRandomList(Node head) {
        

        Node t=head;

        Node res=null,tmp;
        Node ch;

        Node head2=res;
        
        HashMap<Node,Node> hs=new HashMap<>();
       


        while (t!=null) {
            
            hs.put(t,new Node(t.val));

            t=t.next;

        }

    
        t=head;

        while (t!=null) {
            
            

            if(res==null)
            {
                res=hs.get(t);
                head2=res;
                

                res.random=hs.get(t.random);

            }


            res.next=hs.get(t.next);

            res.random=hs.get(t.random);
            
            res=res.next;
            

            t=t.next;
            
        }

        return head2;

    }*/


    //another solution


    public Node copyRandomList(Node head) {


        if(head==null)
            return head;

        Node tmp=head;
        Node old=new Node(head.val);
        Node oldH=old;

        HashMap<Node,Node> hs=new HashMap<>();

        hs.put(head,oldH);

        while(tmp.next!=null)
        {

            old.next=new Node(tmp.next.val);

            old=old.next;
            tmp=tmp.next;

            hs.put(tmp,old);

        }

        tmp=head;
        old=oldH;

        while (tmp!=null) {
            
            old.random=hs.get(tmp.random);

            tmp=tmp.next;
            old=old.next;


        }

        return oldH;
    
    }
}