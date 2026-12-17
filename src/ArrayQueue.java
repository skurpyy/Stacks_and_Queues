public class ArrayQueue {

    private int[] arr;
    private int front;
    private int rear;
    private int capacity;

    public ArrayQueue(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        front = 0;
        rear = -1;

    }

    public boolean isEmpty() {
        return front > rear;
    }

    public boolean isFull() {
        return rear == capacity - 1;
    }

    // TODO: Implement enqueue()
    public void enqueue(int value) {
        if(isFull()){
            System.out.println("Queue overflow! Cannot enqueue " + value);
            return;
        }
        rear++;
        arr[rear] = value;
        capacity++;
    }

    // TODO: Implement dequeue()
    public int dequeue() {
        if(isEmpty()){
            System.out.println("Queue underflow! Cannot dequeue.");
            return -1;
        }
        int value = arr[front];
        front++;
        capacity--;
        return value;

    }

    // TODO: Implement front()
    public int front() {
        if(isEmpty()){
            System.out.println("Queue is empty!");
            return -1;
        }
        return arr[front];
    }

    public void printQueue() {
        System.out.print("Queue (front → rear): ");
        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
