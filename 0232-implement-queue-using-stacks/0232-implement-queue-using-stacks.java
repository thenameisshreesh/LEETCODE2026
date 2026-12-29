class MyQueue {




    Stack<Integer> st=new Stack<>();
    Stack<Integer> st2=new Stack<>();

    ArrayList<Integer> al=new ArrayList<>();
    
    public MyQueue() {
        
    }
    
    public void push(int x) {
        st.push(x);
    }
    
    public int pop() {
        
        while (!st.isEmpty()) {
            al.add(st.pop());
        }

        int ret=al.get(al.size()-1);
        al.remove(al.size()-1);

        while (!al.isEmpty()) {
            st.add(al.get(al.size()-1));
            al.remove(al.size()-1);
        }

        return ret;
    }
    
    public int peek() {
        
        while (!st.isEmpty()) {
            al.add(st.pop());
        }

        int ret=al.get(al.size()-1);

        while (!al.isEmpty()) {
            st.add(al.get(al.size()-1));
            al.remove(al.size()-1);
        }

        return ret;


    }
    
    public boolean empty() {

        return st.isEmpty();
        
    }



}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */