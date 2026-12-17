
public class LinkedListQueueTest {
    public static void main(String[] args) {
        LinkedListQueue queue2 = new LinkedListQueue();

        queue2.enqueue(3);
        queue2.enqueue(1);
        queue2.enqueue(5);

        System.out.println(queue2.dequeue());
        System.out.println(queue2.dequeue());

        queue2.enqueue(9);

        System.out.println(queue2.front());

        queue2.printQueue();
    }
}
