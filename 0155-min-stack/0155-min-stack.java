class MinStack {


    //brute force

    /*Stack<Integer> s;
    PriorityQueue<Integer> pq;

    public MinStack() {

        s=new Stack<>();

        pq=new PriorityQueue<>();
        
    }
    
    public void push(int value) {
        s.push(value);
        pq.add(value);
    }
    
    public void pop() {
        int val=s.pop();
        pq.remove(val);
    }
    
    public int top() {
        return s.peek();
        
    }
    
    public int getMin() {
        return pq.peek();
    }*/

    //optimal

    Stack<int[]> s;

    public MinStack()
    {

        s=new Stack<int []>();


    }



    public void pop()
    {

        s.pop();

    }

    public int top()
    {

        int arr[]=s.peek();
        return arr[0];

    }


    public int getMin()
    {
        int arr[]=s.peek();
        return arr[1];
    }


    public void push(int value)
    {

        if(s.isEmpty())
        {
            s.push(new int[]{value,value});
        }else
        {
            int arr[]=s.peek();

            if(arr[1]<value)
                s.push(new int[]{value,arr[1]});
            else
                s.push(new int[]{value,value});

        }

    }

}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */