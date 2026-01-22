package collections_List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List; 

public class ArrayListDemo2 {

	public static void main(String[] args) {
		
		// Create an ArrayList (raw type - typically use generics like ArrayList<String> for better practice)
		ArrayList al = new ArrayList();
		
		// Add String elements to the ArrayList
		al.add("y");
		al.add("b");
		al.add("a");
		al.add("z");
		al.add("d");
		al.add("c");
		
		// Create a new ArrayList to demonstrate addition/removal
		ArrayList alAdd = new ArrayList();
		
		// Adding all elements from 'al' into 'alAdd'
		alAdd.addAll(al);
		System.out.println(alAdd); 
		System.out.println("----------------------------");
		
		// Removing all elements present in 'al' from 'alAdd'
		// Since 'alAdd' is a copy of 'al', this makes 'alAdd' empty.
		alAdd.removeAll(al);
		System.out.println(alAdd); 
		System.out.println("----------------------------");
		
		// Sorts the elements of 'al' in their natural order (alphabetical for Strings)
		Collections.sort(al);
		System.out.println(al); 
		System.out.println("----------------------------");
		
		// Sorts the elements of 'al' in reverse of their natural order (descending alphabetical)
		Collections.sort(al, Collections.reverseOrder());
		System.out.println(al); 
		System.out.println("----------------------------");
		
		
		// Declares and initializes a String array
		String ar[]= {"java", "python","c","c++"};
		
		// Prints each element of the array using an enhanced for-loop
		for(String value: ar) {
			System.out.println(value);
		}
		
		System.out.println("----------------------------");
		
		// Converting the String array 'ar' into an ArrayList
		// Arrays.asList(ar) returns a fixed-size List backed by the specified array.
		// A new ArrayList is then constructed using this List.
		ArrayList convert = new ArrayList(Arrays.asList(ar));
		System.out.println(convert); 
	}

}