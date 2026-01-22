package collections_List; // Declares the package where this class resides

import java.util.Collections; // Imports the Collections utility class, which provides static methods for sorting, searching, etc.
import java.util.LinkedList; // Imports the LinkedList class.

public class LinkedListDemo2 { // Defines the main class

	public static void main(String[] args) { // The main method, where program execution begins
		
		// 1. Creating the first LinkedList (l)
		// Creates a new, empty LinkedList object.
		LinkedList l = new LinkedList(); 
		
		// Adding String elements to LinkedList 'l'
		l.add("A");
		l.add("C");
		l.add("B");
		l.add("D");
		l.add("F");
		l.add("E");
		
		// 2. Creating the second LinkedList (ll)
		// Creates a new, empty LinkedList object.
		LinkedList ll = new LinkedList(); 
		
		// 3. addAll (Bulk Operation)
		// Adds all elements from list 'l' into list 'll'.
		ll.addAll(l);
		
		// Prints the content of list 'll'.
		System.out.println(ll); 
		
		System.out.println("---------------------------------");
		
		// 4. removeAll (Bulk Operation)
		// Removes all elements from list 'll' that are also contained within itself, effectively clearing 'll'.
		ll.removeAll(ll);
		
		// Prints the content of list 'll' (should be empty: []).
		System.out.println(ll); 
		System.out.println("---------------------------------");
		
		// 5. Sorting (Ascending/Natural Order)
		// Uses the static sort method from the Collections class to sort list 'l' alphabetically.
		Collections.sort(l);
		
		// Prints the sorted content of list 'l'.
		System.out.println(l); 
		System.out.println("---------------------------------");
		
		// 6. Sorting (Descending/Reverse Order)
		// Uses the static sort method with a reverseOrder() Comparator to sort 'l' in reverse alphabetical order.
		Collections.sort(l, Collections.reverseOrder());
		
		// Prints the reverse sorted content of list 'l'.
		System.out.println(l);
	}

}