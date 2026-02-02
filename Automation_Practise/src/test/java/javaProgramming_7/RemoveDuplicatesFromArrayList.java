package javaProgramming_7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesFromArrayList {

	public static void main(String[] args) {
		
		ArrayList <Integer> list = new ArrayList<Integer>(Arrays.asList(1,3,4,3,67,4,8));
		
		System.out.println("Before removing duplicate: " + list);
		
		Set<Integer> set = new LinkedHashSet<Integer>(list);
		
		ArrayList <Integer> result = new ArrayList<Integer>(set);
		
		System.out.println("After removing duplicate: " + result);
		
		
		

	}

}
