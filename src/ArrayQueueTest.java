
public class ArrayQueueTest {
    public static void main(String[] args) {
        ArrayQueue queue1 = new ArrayQueue(5);

        queue1.enqueue(8);
        queue1.enqueue(3);

        System.out.println(queue1.dequeue());

        queue1.enqueue(7);
        queue1.enqueue(2);

        System.out.println(queue1.dequeue());

        System.out.println(queue1.front());

        queue1.printQueue();
    }
}
