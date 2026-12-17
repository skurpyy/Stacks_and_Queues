
public class LLStackTest {
    public static void main(String[] args) {
        LinkedListStack stack2 = new LinkedListStack();

        stack2.push(5);
        stack2.push(9);
        stack2.push(1);

        System.out.println(stack2.pop());

        stack2.push(7);

        System.out.println(stack2.peek());

        stack2.printStack();
    }
}
