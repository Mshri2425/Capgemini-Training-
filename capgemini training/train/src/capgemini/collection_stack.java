package capgemini;
import java.util.*;

public class collection_stack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Stack<Integer> stack = new Stack<>();

	        // Push elements (add to top)
	        stack.push(10);
	        stack.push(20);
	        stack.push(30);
	        stack.push(40);
	        stack.push(50);

	        System.out.println("Stack after pushing: " + stack); // [10, 20, 30]
	        
	        int peek=stack.peek();
	        System.out.println("peek element in stack is : "+peek);
	        // Pop elements (remove from top)
	        int popped = stack.pop();
	        System.out.println("Popped element: " + popped); // 30

	        System.out.println("Stack after popping: " + stack); // [10, 20]
	}

}
