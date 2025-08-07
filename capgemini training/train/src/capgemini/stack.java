package capgemini;
import java.util.*;

public class stack {
	int maxSize;
    int[] stack;
    int top;

    // Constructor
    public stack(int size) {
        maxSize = size;
        stack = new int[maxSize];
        top = -1;
    }

    // Push operation
    public void push(int value) {
        if (top == maxSize - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        stack[++top] = value;
    }

    // Pop operation
    public int pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return stack[top--];
    }

    // Peek operation
    public int peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top];
    }

    // Display stack elements
    public void display() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Stack elements: ");
        for (int i = 0; i <= top; i++) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		stack s = new stack(5); // use the current class name 'stack'

        s.push(10);
        s.push(20);
        s.push(30);
        s.display(); // Output: 10 20 30

        System.out.println("Peek: " + s.peek()); // 30

        System.out.println("Popped: " + s.pop()); // 30
        s.display(); // Output: 10 20

        System.out.println("Peek: " + s.peek()); // 20
    }
}