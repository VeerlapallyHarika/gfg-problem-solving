class MyStack {
    Queue<Integer> q = new LinkedList<>();

    void push(int x) {
        // code here
        q.offer(x);
        int n=q.size();
        for(int i=1;i<n;i++) q.offer(q.poll());
    }

    void pop() {
        if(!q.isEmpty()) q.poll();
        // code here
    }

        
    int top() {
        // code here
        if(!q.isEmpty())  return q.peek();
        else return -1;
    }
        

    int size() {
        // code here
        return q.size();
    }
}