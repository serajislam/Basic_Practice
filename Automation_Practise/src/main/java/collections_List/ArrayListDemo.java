package collections_List;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		// 1. Creation and Initial Population
		// Creates an ArrayList object using the raw type (not recommended, use ArrayList<Object> or specific type)
		ArrayList al = new ArrayList();
		
		// Adds heterogeneous (mixed type) elements to the ArrayList
		al.add(10);        // Integer
		al.add(15.99);     // Double
		al.add(null);      // Null value
		al.add('A');       // Character
		al.add("Hello");   // String
		al.add(true);      // Boolean
		
		// Prints the entire ArrayList (calls the toString() method internally)
		System.out.println(al);
		System.out.println("---------------------------------");
		
		// 2. Retrieving Size
		// Retrieves and prints the number of elements currently in the ArrayList
		System.out.println(al.size());
		System.out.println("---------------------------------");
		
		// 3. Retrieving by Index
		// Retrieves and prints the element at the specified index (index 3 is 'A')
		System.out.println(al.get(3));
		System.out.println("---------------------------------");
		
		// 4. Adding by Specific Index
		// Inserts the value 25 at the specified index (index 6).
		// Existing elements from index 6 onwards are shifted to the right.
		al.add(6, 25);
		System.out.println("After insertion of specific index: " + al);
		System.out.println("---------------------------------");
		
		// 5. Reading Objects (Iteration)
		// Reads and prints each object in the ArrayList using a for-each loop (enhanced for loop)
		for(Object ob: al) {
			System.out.println(ob);
		}
		
		System.out.println("---------------------------------");
		
		// Reads and prints each object in the ArrayList using an Iterator
		Iterator it = al.iterator(); // Gets an Iterator object for the list
		while(it.hasNext()) {        // Checks if there is a next element
			System.out.println(it.next()); // Retrieves and moves to the next element
		}
		
		System.out.println("---------------------------------");
		
		// 6. Removing Elements
		// Removes the element at the specified index (index 0, which is 10)
		al.remove(0);
		System.out.println("After removing index o: " + al);
		System.out.println("---------------------------------");
		
		// Removes the first occurrence of the specified object ("Hello")
		al.remove("Hello");
		System.out.println("After removing index Hello : " + al);
		System.out.println("---------------------------------");
		
		// 7. Insertion (Adding)
		// Inserts the String "java" at index 2. Elements at and after index 2 are shifted right.
		al.add(2,"java");
		System.out.println(al);
		System.out.println("---------------------------------");
		
		// 8. Replacing Element
		// Replaces the element at index 2 (which is now "java") with "Python"
		al.set(2, "Python");
		System.out.println(al);
		System.out.println("---------------------------------");
		
		// 9. Searching
		// Checks if the ArrayList contains the element "java" (should be false, as it was replaced)
		System.out.println(al.contains("java"));
		System.out.println("---------------------------------");
		
		// Checks if the ArrayList contains the element "Python" (should be true)
		System.out.println(al.contains("Python"));
		System.out.println("---------------------------------");
		
		// 10. Checking Empty Status
		// Checks if the ArrayList contains no elements (should be false)
		System.out.println(al.isEmpty());
		System.out.println("---------------------------------");
	}
}