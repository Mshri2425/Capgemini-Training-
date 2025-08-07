package capgemini;
import java.util.*;

public class collection_linkedlist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> li=new LinkedList<>();
		li.addFirst(10);
		li.addFirst(20);
		li.addFirst(30);
		System.out.println("linked list after inserting at the beginning : "+li);
		
		li.addLast(40);
		li.addLast(60);
		li.addLast(80);
		System.out.println("linked list after inserting at the last : "+li);

		li.add(3,90);
		System.out.println("linked list after inserting value at the middle : "+li);
		
		System.out.println("----------------------------------------------------------");

		li.removeFirst();
		System.out.println("linked list after deleting at the beginning : "+li);
		
		li.removeLast();
		System.out.println("linked list after deleting at the last : "+li);
		
		li.remove(2);
		System.out.println("linked list after deleting at the middle : "+li);
		
		li.remove(Integer.valueOf(60));
		System.out.println("linked list after deleting by value : "+li);
		
		System.out.println("--------------------------------------------------------");

		int valueToSearch = 10;
		if (li.contains(valueToSearch)) {
			System.out.println(valueToSearch + " found at index: " + li.indexOf(valueToSearch));
	    }
		else {
			System.out.println(valueToSearch + " not found.");
	    }
		System.out.println("------------------------------------------------------------");
		
		 // For-each loop
        System.out.print("Using for-each loop:");
        for (int num : li) {
            System.out.print(num+" ");
        }
        System.out.println("");

        // For loop with index
        System.out.print("Using for loop with index:");
        for (int i = 0; i < li.size(); i++) {
            System.out.print(li.get(i)+" ");
        }
        System.out.println("");

        // Using iterator
        System.out.print("Using iterator:");
        Iterator<Integer> it = li.iterator();
        while (it.hasNext()) {
            System.out.print(it.next()+" ");
        }
        System.out.println("");
		System.out.println("------------------------------------------------------------");
	}
}
