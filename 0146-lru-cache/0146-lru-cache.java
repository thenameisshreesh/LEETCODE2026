class Node{

    
    int val;
    int key;

    Node prev,next;

    public Node(int key,int val)
    {

        this.key=key;
        this.val=val;
        prev=next=null;

    }


}




public class LRUCache {
    

    
    Node head=new Node(-1,-1),tail=new Node(-1,-1);

    HashMap<Integer,Node> hs=new HashMap<>();

    int limit=0;

    public LRUCache(int capacity) {
        
        limit=capacity;
        head.next=tail;
        tail.prev=head;


    }
    
    public int get(int key) {

        if(!hs.containsKey(key))
            return -1;
        
        Node create=hs.get(key);
        int ans=create.val;

        hs.remove(key);
        delNode(create);
        addNode(create);

        hs.put(key,create);

        return ans;
        
    }
    
    public void put(int key, int value) {
        
        
        if(hs.containsKey(key))
        {

            Node tmp=hs.get(key);

            delNode(tmp);

            hs.remove(key);

        }else if(hs.size()==limit)
        {
 
            hs.remove(tail.prev.key);
            delNode(tail.prev);
           
        }


        hs.put(key, new Node(key,value));

        addNode(hs.get(key));



    }


    void addNode(Node cur)
    {

        Node oldN=head.next;
        head.next=cur;
        cur.next=oldN;
        oldN.prev=cur;
        cur.prev=head;
        

    }


    void delNode(Node cur)
    {

        Node nxt=cur.next;
        Node prv=cur.prev;

        nxt.prev=prv;
        prv.next=nxt;
        

    }



}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */