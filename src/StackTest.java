public class StackTest {
    public static void main(String[] args) {
ArrayStack stack1 = new ArrayStack(5);
        stack1.push(10);
        stack1.push(20);
        stack1.push(30);

        System.out.println(stack1.pop());
        System.out.println(stack1.pop());

        stack1.push(40);

        System.out.println(stack1.peek());

        stack1.printStack();
    }
}
