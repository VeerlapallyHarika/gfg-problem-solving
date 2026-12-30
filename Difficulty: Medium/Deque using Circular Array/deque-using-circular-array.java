
class myDeque {
    int[] arr;
    int front, rear, capacity, size;

    public myDeque(int n) {
        arr = new int[n];
        front = 0;
        rear = -1;
        size = 0;
        capacity = n;
    }

    public void insertFront(int x) {
        if (size == capacity) return;

        if (size == 0) {
            front = rear = 0;
        } else {
            front = (front - 1 + capacity) % capacity;
        }

        arr[front] = x;
        size++;
    }

    public void insertRear(int x) {
        if (size == capacity) return;

        if (size == 0) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % capacity;
        }

        arr[rear] = x;
        size++;
    }

    public void deleteFront() {
        if (size == 0) return;

        if (size == 1) {
            front = 0;
            rear = -1;
        } else {
            front = (front + 1) % capacity;
        }

        size--;
    }

    public void deleteRear() {
        if (size == 0) return;

        if (size == 1) {
            front = 0;
            rear = -1;
        } else {
            rear = (rear - 1 + capacity) % capacity;
        }

        size--;
    }

    public int frontEle() {
        return size == 0 ? -1 : arr[front];
    }

    public int rearEle() {
        return size == 0 ? -1 : arr[rear];
    }
}
