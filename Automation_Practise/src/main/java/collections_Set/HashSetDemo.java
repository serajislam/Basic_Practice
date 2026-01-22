package collections_Set;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

	public static void main(String[] args) {

		// 1. Instantiating a raw HashSet (stores heterogenous objects)
		HashSet hs = new HashSet();

		// 2. Adding objects into the HashSet.
		// Note: HashSet does not maintain insertion order, and duplicates are not allowed.
		hs.add(10); // Adding an Integer
		hs.add('A'); // Adding a Character
		hs.add("Hello"); // Adding a String
		hs.add(20.70); // Adding a Double
		hs.add(true); // Adding a Boolean
		hs.add(null); // Adding null (only one null is allowed)

		// 3. Printing the entire HashSet
		// Output order is not guaranteed and may vary.
		System.out.println("All added value: " +  hs);
		System.out.println("____________________________________");
		
		//getting size 
		System.out.println("Total size: " + hs.size());
		System.out.println("____________________________________");
		// 4. Removing a specific object ('A') from the HashSet
		hs.remove('A');

		// Printing the HashSet after removal
		System.out.println("After removing object: " + hs);
		System.out.println("____________________________________");

		// 5. Checking if the HashSet contains a specific value (10)
		System.out.println(hs.contains(10)); // Returns true or false
		System.out.println("____________________________________");

		// 6. Checking if the HashSet is empty
		System.out.println(hs.isEmpty()); // Returns true or false
		System.out.println("____________________________________");

		// 7. Reading objects from the HashSet using a **for-each loop**
		System.out.println("Elements printed using for-each loop:");
		for(Object ob:hs) {
			System.out.println(ob);
		}

		System.out.println("____________________________________");

		// 8. Reading objects from the HashSet using an **Iterator**
		System.out.println("Elements printed using Iterator:");
		Iterator it = hs.iterator(); // Get an Iterator object
		while(it.hasNext()) { // Checks if there is a next element
			System.out.println(it.next()); // Retrieves the next element and moves the cursor
		}
		System.out.println("____________________________________");

		// 9. Instantiating a **generic** HashSet (stores only Integer objects)
		HashSet <Integer> evenNum = new HashSet <Integer>();
		// Adding integer objects
		evenNum.add(2);
		evenNum.add(4);
		evenNum.add(6);
		evenNum.add(8);
		evenNum.add(10);
		System.out.println("evenNum HashSet: " + evenNum);

		System.out.println("____________________________________");

		// 10. Demonstrating set operations - **addAll()** (Union)
		HashSet <Integer> Nums = new HashSet <Integer>();
		// Copying all elements from evenNum to Nums (Set Union operation)
		Nums.addAll(evenNum);
		Nums.add(12); // Adding one more element to Nums
		System.out.println("Nums HashSet after addAll and adding 12: " + Nums);

		System.out.println("____________________________________");

		// 11. Demonstrating set operations - **removeAll()** (Difference)
		// Removing all elements in evenNum from Nums (Set Difference operation)
		Nums.removeAll(evenNum);
		System.out.println("Nums HashSet after removing all elements of evenNum: " + Nums);
		// The only element remaining should be 12.
	}
}