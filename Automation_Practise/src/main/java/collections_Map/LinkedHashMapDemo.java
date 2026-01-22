package collections_Map;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

// Defines a class to demonstrate LinkedHashMap functionalities
public class LinkedHashMapDemo {

	// The main method where the program execution begins
	public static void main(String[] args) {
		
		// 1. LinkedHashMap Initialization
		
		// Declares and initializes a LinkedHashMap named 'h'.
		// The keys are Integer type, and the values are String type.
		// LinkedHashMap maintains the insertion order of elements.
		LinkedHashMap  h = new LinkedHashMap();
		
		// 2. Adding Elements
		
		// adding element into map (Key-Value pairs)
		// The key-value pairs are stored in the order they are inserted.
		h.put(101, "Eva");
		h.put(102, "Emily");
		h.put(103, "Ana");
		h.put(104, "Avril");
		h.put(105, "Brishty");
		
		// 3. Basic Utility Methods
		
		// printing all key-value pairs. 
		// Notice the output preserves the insertion order.
		System.out.println(h);
		System.out.println("-----------------------------------------------------");
		
		// size: Prints the total number of key-value mappings in the map (currently 5).
		System.out.println(h.size());
		System.out.println("-----------------------------------------------------");
		
		// is empty: Checks if the map contains any key-value mappings (returns false).
		System.out.println(h.isEmpty());
		System.out.println("-----------------------------------------------------");
		
		// contains key: Checks if the map contains a mapping for the specified key (101).
		System.out.println(h.containsKey(101));
		System.out.println("-----------------------------------------------------");
		
		// contains value: Checks if the map maps one or more keys to the specified value ("Ana").
		System.out.println(h.containsValue("Ana"));
		System.out.println("-----------------------------------------------------");
		
		// get value based on index: Retrieves the value mapped to the specified key (101).
		System.out.println(h.get(101));
		System.out.println("-----------------------------------------------------");
		
		// remove: Removes the key-value mapping for the specified key (105).
		h.remove(105);
		// Prints the map again to show the removed element.
		System.out.println(h);
		System.out.println("-----------------------------------------------------");
		
		// values: Returns a Collection view of all the values contained in the map.
		System.out.println(h.values());
		System.out.println("-----------------------------------------------------");
		
		// entrySet: Returns a Set view of the mappings contained in this map (Key=Value pairs).
		System.out.println(h.entrySet());
		System.out.println("-----------------------------------------------------");
		
		// 4. Iteration using Enhanced For Loop
		
		// getting only key using enhanced for loop (Iterates over the Set returned by keySet()) 
		for(Object ob: h.keySet()) {
			System.out.println(ob); // Prints the current key
		}
		
		// getting only value using enhanced for loop (Iterates over the Collection returned by values())
		System.out.println("-----------------------------------------------------");
		for(Object ob: h.values()) {
			System.out.println(ob); // Prints the current value
		}
		System.out.println("-----------------------------------------------------");
		
		// getting key & value using enhanced for loop 
		// Iterates over keys, and uses get(key) to retrieve the corresponding value.
		for(Object ob:h.keySet()) {
			System.out.println(ob + " " + h.get(ob)); // Prints "Key Value"
		}
		
		System.out.println("-----------------------------------------------------");
		
		// 5. Iteration using Iterator (for Map.Entry)
		
		// getting key & value using for iterator
		// Get the Set of all Map entries (Key-Value pairs).
		Set s = h.entrySet();
		
		// Get an Iterator for the Set of entries.
		Iterator it = s.iterator();
		
		// Loop through all elements in the set.
		while(it.hasNext()) {
			// Get the next element and cast it to a Map.Entry.
			Map.Entry entry = (Entry) it.next();
			
			// Use the Map.Entry methods to print the key and value.
			System.out.println(entry.getKey() + " " + entry.getValue());
		}

	}

}