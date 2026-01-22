package collections_List; // Declares the package where this class resides

import java.util.Iterator; // Imports the Iterator interface, used for traversing elements
import java.util.LinkedList; // Imports the LinkedList class, which implements the List interface

public class LinkedListDemo { // Defines the main class

	public static void main(String[] args) { // The main method, where program execution begins
		
		// 1. Creation
		// Creates a new, empty LinkedList object that can store various types of elements.
		LinkedList l = new LinkedList(); 
		
		// 2. Adding Elements
		// Adds elements to the end of the LinkedList (current list: [10, 20.9, true, "Hello", 'A'])
		l.add(10); 
		l.add(20.90); 
		l.add(true); 
		l.add("Hello"); 
		l.add('A'); 
		
		// Prints the entire list's content.
		System.out.println(l); 
		System.out.println("---------------------------------");
		
		// 3. Contains (Checking for presence)
		// Checks and prints if the list contains the element 'A'.
		System.out.println(l.contains('A')); 
		System.out.println("---------------------------------");
		
		
		// 4. Retrieving based on index (Get)
		// Retrieves and prints the element at index 1 (the second element, which is 20.90).
		System.out.println(l.get(1)); 
		System.out.println("---------------------------------");
		
		// 5. Retrieving size
		// Prints the total number of elements in the list (currently 5).
		System.out.println(l.size()); 
		System.out.println("---------------------------------");
		
		// 6. Removing Element
		// Removes the element at index 3 (which is "Hello").
		l.remove(3); 
		// Prints the modified list (now: [10, 20.9, true, A]).
		System.out.println(l); 
		System.out.println("---------------------------------");
		
		// Printing elements using the enhanced for-loop (for-each loop)
		for(Object ob:l) { // Iterates over each element in the list.
			System.out.println(ob); // Prints the current element.
		}
		
		System.out.println("---------------------------------");
		
		// Printing elements using an Iterator
		Iterator it = l.iterator(); // Gets an Iterator for list traversal.
		while(it.hasNext()) { // Checks if there are more elements to process.
			System.out.println(it.next()); // Retrieves and prints the next element.
		}
		System.out.println("---------------------------------");
		
		// 9. is Empty
		// Checks and prints if the list is empty.
		System.out.println(l.isEmpty()); 
		System.out.println("---------------------------------");

		// 10. Insertion (Adding at a specific index)
		// Inserts the String "java" at index 2. Existing elements are shifted right.
		// Current list: [10, 20.9, java, true, A]
		l.add(2, "java");
		System.out.println(l); 
		System.out.println("---------------------------------");
		
		// 11. Replacing Element (Set)
		// Replaces the element at index 3 (which is 'true') with the boolean 'false'.
		// Current list: [10, 20.9, java, false, A]
		l.set(3, false); 
		System.out.println(l);
	}

}