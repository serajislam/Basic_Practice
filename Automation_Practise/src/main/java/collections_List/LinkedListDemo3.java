package collections_List; // Declares the package where this class resides

import java.util.LinkedList; // Imports the LinkedList class.

public class LinkedListDemo3 { // Defines the main class

	public static void main(String[] args) { // The main method, where program execution begins
		
		// 1. Creation
		// Creates a new, empty LinkedList object.
		LinkedList l = new LinkedList();
		
		// Adding elements to the end of the list.
		l.add("Dog");
		l.add("Cat");
		l.add("Elephant");
		l.add("Zibra");
		// Current list: ["Dog", "Cat", "Elephant", "Zibra"]
		
		// Prints the content of the list.
		System.out.println(l); 
		System.out.println("---------------------------------");
		
		// 2. Specialized Insertion Methods (Deque functionality)
		
		// Inserts the element "Tiger" at the beginning (head) of the list.
		l.addFirst("Tiger"); 
		// Inserts the element "Horse" at the end (tail) of the list.
		l.addLast("Horse");
		
		// Prints the modified list.
		// Current list: ["Tiger", "Dog", "Cat", "Elephant", "Zibra", "Horse"]
		System.out.println(l);
		System.out.println("---------------------------------");
		
		
		// 3. Specialized Retrieval Methods (Deque functionality)
		
		// Retrieves and prints the element at the beginning (head) of the list ("Tiger").
		System.out.println(l.getFirst()); 
		System.out.println("---------------------------------");
		
		// Retrieves and prints the element at the end (tail) of the list ("Horse").
		System.out.println(l.getLast());
		
		System.out.println("---------------------------------");
		
		// 4. Specialized Removal Methods (Deque functionality)
		
		// Removes the first element ("Tiger") from the list.
		l.removeFirst();
		// Removes the last element ("Horse") from the list.
		l.removeLast();
		
		// Prints the final content of the list.
		// Final list: ["Dog", "Cat", "Elephant", "Zibra"]
		System.out.println(l);
		
		
		
		

	}

}