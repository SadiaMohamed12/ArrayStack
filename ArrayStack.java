import java.util.Arrays;

public class ArrayStack<A> {
    private int top;
    private A[] myStack;
    private final static int DEFAULT_SIZE = 2;

    public ArrayStack() {
        this(DEFAULT_SIZE);
    }

    public ArrayStack(int newCapacity) {
        top = 0;
        myStack = (A[]) new Object[newCapacity];
    }

    public int size() {
        return top;
    }

    private void expandCapacity() {
        myStack = Arrays.copyOf(myStack, myStack.length * 2);
    }

    public void push(A newElement) {
        if (size() == myStack.length)
            expandCapacity();
        myStack[top++] = newElement;
    }

    public boolean isEmpty() {
        return top == 0;
    }

    public A pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty! Nothing to pop.");
            return null;
        }
        A elementRemoved = myStack[--top];
        myStack[top] = null;
        return elementRemoved;
    }

    public A peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty! Nothing to peek.");
            return null;
        }
        return myStack[top - 1];
    }

    public boolean search(A element) {
        for (int i = 0; i < top; i++) {
            if (myStack[i].equals(element)) {
                return true;
            }
        }
        return false;
    }

    public void displayMessage() {
        if (isEmpty()) {
            System.out.println("[Empty Stack]");
            return;
        }
        System.out.print("[");
        for (int i = 0; i < top; i++) {
            System.out.print(myStack[i]);
            if (i < top - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
