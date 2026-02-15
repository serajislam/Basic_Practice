package javaProgramming_7;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class RemoveDuplicatesFromArray {

	public static void main(String[] args) {
		
		Integer arr [] = {2,1,3,4,1,4,2};
		System.out.println("Before removing duplicate: " + Arrays.toString(arr));
		
		LinkedHashSet<Integer> set = new LinkedHashSet<>(Arrays.asList(arr));
		
		System.out.print("After removing duplicate: ");
		for(Integer num:set) {
			System.out.print(num + "   ");
		}
		
/*		
		// how to find duplicate
		Integer arr [] = {2,1,3,4,1,4,2};
		List<Integer> list = new LinkedList<>(Arrays.asList(arr));
		
		Set<Integer> set = new LinkedHashSet<>();
		Set<Integer> print = new LinkedHashSet<>();
		
		for(Integer i:list) {
			if(!set.add(i)) {
				print.add(i);
			}
		}
		
		System.out.println(print);
		
*/
		

	}

}
