package javaProgramming_7;

import java.util.Arrays;
import java.util.LinkedHashSet;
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
		
		
		

	}

}
