class MyStack {
    Queue<Integer> q;
    public MyStack() {
        q = new LinkedList<>();
    }
    
    public void push(int x) {
        if(q.size()==0){
            q.offer(x);
        } else{
            q.offer(x);
            for(int i=0; i<q.size()-1; i++){
                q.offer(q.peek());
                q.poll();
            }
        }
    }
    
    public int pop() {
        if(q.size()==0){
            return -1;
        }
        return q.poll();
    }
    
    public int top() {
        return q.peek();
        
    }
    
    public boolean empty() {
        if(q.size()==0){
            return true;
        }
        return false;
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */
