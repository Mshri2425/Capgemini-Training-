package capgemini;
import java.util.*;

public class collection_queue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue<Integer> queue = new LinkedList<>();

        // Enqueue (offer) elements
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Queue after adding elements: " + queue); // [10, 20, 30]

        // Peek (view front element)
        System.out.println("Front element: " + queue.peek()); // 10

        // Dequeue (poll) elements
        System.out.println("Removed element: " + queue.poll()); // 10
        System.out.println("Queue after removal: " + queue); // [20, 30]

        // Check if queue is empty
        System.out.println("Is queue empty? " + queue.isEmpty()); // false
        
        System.out.println("---------------------------------------------------------");

        queue.add(10);
        queue.add(20);
        queue.add(30);

        System.out.println("Queue after adding elements: " + queue); // [10, 20, 30]

        // Peek at the front element
        System.out.println("Front element: " + queue.peek()); 

        // Remove elements
        System.out.println("Removed: " + queue.remove()); 
        System.out.println("Queue after removal: " + queue); 
	}

}
