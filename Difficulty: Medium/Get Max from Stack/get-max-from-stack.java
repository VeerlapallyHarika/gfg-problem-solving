class SpecialStack {
    Stack<Integer> st;
    Stack<Integer> maxst;
    public SpecialStack() {
        // Define Stack
        st=new Stack<>();
        maxst=new Stack<>();
    }

    public void push(int x) {
        // Add an element to the top of Stack
        st.push(x);
        if(maxst.isEmpty() || x>=maxst.peek()) maxst.push(x);
        else maxst.push(maxst.peek());
    }

    public void pop() {
        // Remove the top element from the Stack
        if(st.isEmpty()) return;
        st.pop();
        maxst.pop();
    }

    public int peek() {
        // Returns top element of the Stack
        if(st.isEmpty()) return -1;
        return st.peek();
    }

    boolean isEmpty() {
        // Check if the stack is empty
        if(st.isEmpty()) return true;
        else return false;
    }

    public int getMax() {
        // Finds maximum element of Stack
        if(st.isEmpty()) return -1;
         return maxst.peek();
    }
}