package capgemini;
import java.util.*;

class Node {
    int data;
    Node next;
    
    // Constructor
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedListExample {
    Node head;

    // Insert at end
    public void insert(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // Traverse
    public void traverse() {
        Node temp = head;
        System.out.println("Linked List:");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Delete by value
    public void delete(int value) {
        if (head == null) return;

        if (head.data == value) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.data != value) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
        }
    }

    // Search by value
    public boolean search(int value) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == value) return true;
            temp = temp.next;
        }
        return false;
    }
    
    
public class Linked_List {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedListExample list = new LinkedListExample();

        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);

        list.traverse(); // Output: 10 20 30 40

        System.out.println("Search 30: " + list.search(30)); // true
        System.out.println("Search 50: " + list.search(50)); // false

        list.delete(20);
        list.traverse(); // Output: 10 30 40
        }
		
	}

}
