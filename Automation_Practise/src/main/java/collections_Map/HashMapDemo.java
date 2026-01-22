package collections_Map; 

import java.util.HashMap; // Imports the HashMap class
import java.util.Iterator; // Imports the Iterator interface (used for iteration)
import java.util.Map; // Imports the Map interface (used for type hinting and entry sets)
import java.util.Map.Entry;
import java.util.Set; // Imports the Set interface (used for key set and entry set)

// The main class demonstrating HashMap
public class HashMapDemo {

	// The main method where the program execution begins
	public static void main(String[] args) {
		
		HashMap  hm = new HashMap(); // Non-generic declaration (commented out)
		// Declaration and instantiation of a HashMap named 'hm' with Integer keys and String values
		//HashMap <Integer, String> hm = new HashMap();
		//Map <Integer, String> hm = new HashMap(); // Polymorphic declaration using Map interface (commented out)
		//Map  hm = new HashMap(); // Non-generic polymorphic declaration (commented out)
		
		//adding element into map (Key-Value pairs)
		hm.put(100, "John"); // Inserts key 100 with value "John"
		hm.put(101, "Dev"); // Inserts key 101 with value "Dev"
		hm.put(102, "Ben"); // Inserts key 102 with value "Ben"
		hm.put(103, "Jake"); // Inserts key 103 with value "Jake"
		hm.put(104, "Jack"); // Inserts key 104 with value "Jack"
		hm.put(105, "X"); // Inserts key 105 with value "X"
		
		// Prints the entire HashMap (output format is usually {key1=value1, key2=value2, ...})
		System.out.println(hm);
		
		System.out.println("-----------------------------------------------------");
		
		// size - returns the number of key-value mappings in this map
		System.out.println(hm.size());
		System.out.println("-----------------------------------------------------");
		
		// isempty - returns true if this map contains no key-value mappings
		System.out.println(hm.isEmpty());
		System.out.println("-----------------------------------------------------");
		
		// containsKey - returns true if the map contains a mapping for the specified key
		System.out.println(hm.containsKey(103));
		System.out.println("-----------------------------------------------------");
		// containsValue - returns true if the map maps one or more keys to the specified value
		System.out.println(hm.containsValue("Ben"));
		System.out.println("-----------------------------------------------------");
		
		// get - returns the value to which the specified key is mapped, or null if this map contains no mapping for the key
		System.out.println(hm.get(102));
		System.out.println("-----------------------------------------------------");
		
		// remove - removes the mapping for the specified key from this map if it is present
		hm.remove(105);
		// Prints the HashMap after removal
		System.out.println(hm);
		System.out.println("-----------------------------------------------------");
		
		// keySet - returns a Set view of the keys contained in this map
		System.out.println(hm.keySet());
		System.out.println("-----------------------------------------------------");
		
		// values - returns a Collection view of the values contained in this map
		System.out.println(hm.values());
		System.out.println("-----------------------------------------------------");
		
		// entrySet - returns a Set view of the mappings (key-value pairs) contained in this map
		System.out.println(hm.entrySet());
		System.out.println("-----------------------------------------------------");
		
		// getting only key using enhanced for loop (Iterating over the key set)
		for(Object ob:hm.keySet()) {
			// Prints each key
			System.out.println(ob);
		}
		
		System.out.println("-----------------------------------------------------");
		
		// getting only value using enhanced for loop (Iterating over the values collection)
			for(Object ob:hm.values()) {
					// Prints each value
					System.out.println(ob);
				}
			
			
		
		// getting o key & value using enhanced for loop (Iterating over keys and using get())
		System.out.println("-----------------------------------------------------");
		for(Object ob:hm.keySet()) {
			// Prints the key followed by its corresponding value (retrieved using hm.get(ob))
			System.out.println(ob + " " +hm.get(ob));
		}
		
		
		System.out.println("-----------------------------------------------------");
		// getting only key & value using for iterator (More efficient way using entrySet)
		// Gets the Set of Map.Entry objects (key-value pairs)
		Set s = hm.entrySet();
		
		// Gets an Iterator for the entry Set
		Iterator it = s.iterator();
		// Loops while the iterator has more elements
		while(it.hasNext()) {
		 // Retrieves the next element (which is a Map.Entry object) and casts it
		 Map.Entry  entry =  (Entry) it.next();
			
			// Prints the key and the value of the current entry
			System.out.println(entry.getKey() + " " + entry.getValue());
			
		}
		
		
			
		} 
	} 