import java.util.Stack;
class myQueue {
    Stack<Integer> input = new Stack<>();
    Stack<Integer> output = new Stack<>();
    void enqueue(int x) {
        input.push(x);
    }
    void dequeue() {
        if(output.isEmpty()) {
            while(!input.isEmpty()) {
                output.push(input.pop());
            }
        }

        if(!output.isEmpty()) {
            output.pop();
        }
    }
    int front() {
        if(output.isEmpty()) {
            while(!input.isEmpty()) {
                output.push(input.pop());
            }
        }
        if(output.isEmpty()) {
            return -1;
        }
        return output.peek();
    }
    int size() {
        return input.size() + output.size();
    }
}