
public class LinkedListQueue {

    private static class Node {
        int data;
        Node next;

        Node(int d) {
            data = d;
            next = null;
        }
    }

    private Node head; // front
    private Node tail; // rear

    public LinkedListQueue() {
        head = null;
        tail = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    // TODO: Implement enqueue()
    public void enqueue(int value) {
        Node newNode = new Node(value);

        // CASE 1: queue is empty
        if (tail == null) {
            head = tail = newNode;
            return;
        }

        // CASE 2: queue NOT empty
        tail.next = newNode;
        tail = newNode;
    }

    // TODO: Implement dequeue()
    public int dequeue() {
        if (head == null) {
            System.out.println("Queue underflow!");
            return -1;
        }

        int value = head.data;
        head = head.next;

        if (head == null) {
            tail = null;
        }

        return value;
    }

    // TODO: Implement front()
    public int front() {
        if (head == null) {
            System.out.println("Queue is empty!");
            return -1;
        }

        return head.data;
    }

    public void printQueue() {
        System.out.println("Queue (front → rear):");

        Node curr = head;

        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.next;
        }

        System.out.println();
    }
}
