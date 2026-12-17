
public class ArrayStack {
    private int[] arr;
    private int top;
    private int capacity;

    public ArrayStack(int size) {
        capacity = size;
        arr = new int[capacity];
        top = -1; // empty stack
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }

    // TODO: Implement push()
    public void push(int value) {
        if (top == capacity - 1){
            System.out.println("Stack overflow! Cannot push " + value);
            return;
        }
        arr[++top] = value;
    }

    // TODO: Implement pop()
    public int pop() {
        if(isEmpty()){
            System.out.println("Stack underflow!");
            return -1;
        }
        return arr[top--];
    }

    // TODO: Implement peek()
    public int peek() {
        if(isEmpty()){
            System.out.println("Stack is empty!");
            return -1;
        }
        return arr[top];
    }

    public void printStack() {
        System.out.println("Stack contents (top → bottom):");
        for (int i = top; i >= 0; i--) {
            System.out.println(arr[i]);
        }
    }
}
