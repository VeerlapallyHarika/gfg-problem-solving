
class MyQueue {
    int[] arr;
    int front, rear, size, capacity;

    public MyQueue(int n) {
        arr = new int[n];
        front = 0;
        rear = -1;
        size = 0;
        capacity = n;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public void enqueue(int x) {
        if (isFull()) return;

        rear = (rear + 1) % capacity;
        arr[rear] = x;
        size++;
    }

    public void dequeue() {
        if (isEmpty()) return;

        front = (front + 1) % capacity;
        size--;
    }

    public int getFront() {
        return isEmpty() ? -1 : arr[front];
    }

    public int getRear() {
        return isEmpty() ? -1 : arr[rear];
    }
}
