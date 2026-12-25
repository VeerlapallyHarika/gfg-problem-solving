class SpecialStack {
    Stack<Integer> st;
    Stack<Integer> minst;
    SpecialStack() {
        // Define Stack
        st=new Stack<>();
        minst=new Stack<>();
    }

    void push(int x) {
        // Add an element to the top of Stack
        st.push(x);
        if(minst.isEmpty() || x<=minst.peek()) minst.push(x);
        else minst.push(minst.peek());
    }

    void pop() {
        // Remove the top element from the Stack
        if(st.isEmpty()) return;
        st.pop();
        minst.pop();
    }

    int peek() {
        // Returns top element of the Stack
        if(st.isEmpty()) return -1;
        return st.peek();
    }

    boolean isEmpty() {
        // Check if stack is empty
        if(st.isEmpty()) return true;
        else return false;
    }

    int getMin() {
        // Finds minimum element of Stack
        if(st.isEmpty()) return -1;
        return minst.peek();
    }
}