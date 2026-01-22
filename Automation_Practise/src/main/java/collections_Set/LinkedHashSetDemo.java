package collections_Set;

import java.util.Iterator;
import java.util.LinkedHashSet;
// Importing the LinkedHashSet class and the Iterator interface

public class LinkedHashSetDemo {

	public static void main(String[] args) {
		
		// 1. Creation and Basic Operations on LinkedHashSet (LHS)
		
		// Creating an instance of LinkedHashSet (non-generic, allows different data types)
		LinkedHashSet lhs = new LinkedHashSet();
		
		// adding objects into LinkedHashSet
		// LHS maintains the insertion order and does not allow duplicates.
		lhs.add(10);        // Integer
		lhs.add(15.30);     // Double
		lhs.add(true);      // Boolean
		lhs.add('A');       // Character
		lhs.add("Hello");   // String
		
		// Adding a duplicate element (will be ignored, but insertion order for existing elements is maintained)
		lhs.add(10);
		
		// printing all the objects (output order will be the insertion order: 10, 15.30, true, A, Hello)
		System.out.println(lhs); 
		
		System.out.println("____________________________________");
		
		//getting size 
		System.out.println("Total size: " + lhs.size());
		System.out.println("____________________________________");
		
		// Checking if a specific element ('A') is present in the set
		System.out.println(lhs.contains('A')); 
		System.out.println("____________________________________");
		
		// Removing an element (true). This method returns true if the element was found and removed.
		System.out.println(lhs.remove(true)); 
		System.out.println("____________________________________");
		
		// Checking if the set is empty (returns false since elements are still present)
		System.out.println(lhs.isEmpty()); 
		System.out.println("____________________________________");
		
		// 2. Iterating/Reading objects from LinkedHashSet
		
		// reading object from linkedhashset using for-each loop
		System.out.println("Elements using for-each loop:");
		for(Object ob : lhs) {
			System.out.println(ob); // Prints elements in insertion order (after 'true' was removed)
		}
		
		System.out.println("____________________________________");
		
		// reading object from linkedhashset using Iterator
		System.out.println("Elements using Iterator:");
		Iterator it = lhs.iterator();
		while(it.hasNext()) { // Checks if there is a next element
			System.out.println(it.next()); // Retrieves and moves to the next element
		}
		
		System.out.println("____________________________________");
		
		// 3. Using Generic LinkedHashSet and Bulk Operations
		
		// Creating a generic LinkedHashSet that only holds Integer objects
		LinkedHashSet <Integer> evenNum = new LinkedHashSet<Integer>();
		evenNum.add(10);
		evenNum.add(20);
		evenNum.add(30);
		evenNum.add(40);
		
		System.out.println("evenNum set: " + evenNum);
		System.out.println("____________________________________");
		
		// Creating a new set and initializing it by copying all elements from evenNum
		LinkedHashSet <Integer> Num = new LinkedHashSet<Integer>();
		Num.addAll(evenNum);
		// Adding one more unique element to the Num set
		Num.add(50);
		// Output shows the union of the two sets (with no duplicates) in insertion order
		System.out.println("Num set after addAll and adding 50: " + Num); 
		System.out.println("____________________________________");
		
		// Removing all elements from Num that are also present in evenNum (Set difference)
		// Since evenNum contains 10, 20, 30, 40, these are removed from Num.
		// Only 50 remains in Num.
		Num.removeAll(evenNum);
		System.out.println("Num set after removeAll(evenNum): " + Num);
		
		
		

	}

}