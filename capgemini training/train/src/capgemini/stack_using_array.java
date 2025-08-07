package capgemini;
import java.util.Stack;

public class stack_using_array {

	class Stack {
	    int maxSize;
	    int top;
	    int[] stackArray;

	    // Constructor
	    Stack(int size) {
	        maxSize = size;
	        stackArray = new int[maxSize];
	        top = -1;
	    }

	    // Push element to stack
	    void push(int value) {
	        if (top == maxSize - 1) {
	            System.out.println("Stack Overflow");
	        } else {
	            stackArray[++top] = value;
	            System.out.println(value + " pushed to stack");
	        }
	    }

	    // Pop element from stack
	    int pop() {
	        if (top == -1) {
	            System.out.println("Stack Underflow");
	            return -1;
	        } else {
	            return stackArray[top--];
	        }
	    }

	    // Peek at the top element
	    int peek() {
	        if (top == -1) {
	            System.out.println("Stack is empty");
	            return -1;
	        } else {
	            return stackArray[top];
	        }
	    }

	    // Check if stack is empty
	    boolean isEmpty() {
	        return top == -1;
	    }

	    // Display stack elements
	    void display() {
	        if (top == -1) {
	            System.out.println("Stack is empty");
	        } else {
	            System.out.print("Stack elements: ");
	            for (int i = 0; i <= top; i++) {
	                System.out.print(stackArray[i] + " ");
	            }
	            System.out.println();
	        }
	    }
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 stack stack = new stack(5);
	        stack.push(10);
	        stack.push(20);
	        stack.push(30);
	        stack.display();
	        System.out.println("Top element: " + stack.peek());
	        System.out.println("Popped: " + stack.pop());
	        stack.display();
	}

}
