public class LinkedListStack {

    private static class Node {
        int data;
        Node next;

        Node(int d) {
            data = d;
            next = null;
        }
    }

    private Node head; // top of stack

    public LinkedListStack() {
        head = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    // TODO: Implement push()
    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
    }

    // TODO: Implement pop()
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack underflow");
            return -1;
        }
        int v = head.data;
        head = head.next;
        return v;

    }

    // TODO: Implement peek()
    public int peek() {
        if (isEmpty()){
            System.out.println("Stack is empty!");
            return -1;
        }
        return head.data;


    }

    public void printStack() {
        System.out.println("Stack contents (top → bottom):");
        Node curr = head;
        while (curr != null) {
            System.out.println(curr.data);
            curr = curr.next;
        }
    }
}
