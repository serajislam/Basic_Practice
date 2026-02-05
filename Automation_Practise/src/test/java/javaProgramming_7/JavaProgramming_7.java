package javaProgramming_7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class JavaProgramming_7 {

	public static void main(String[] args) {

/*
		int num=5;
		for(int i=num;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		

		Integer arr [] = {2,1,3,2,5,6,9};
		System.out.println("Before removing duplicate: " + Arrays.toString(arr));
		
		Set<Integer> set = new LinkedHashSet<>(Arrays.asList(arr));
		System.out.println("After removing duplicate: " );
		for(Integer i:set) {
			System.out.print(i + "  ");
		}
		

		int one = "a".length();
		int ten = "aaaaaaaaaa".length();
		
		for(int i=one;i<=ten;i++) {
			System.out.println(i);
		}
		

		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,2,1,5,6,7));
		Set<Integer> set = new LinkedHashSet<>(list);
		ArrayList<Integer> result = new ArrayList<>(set);
		
		System.out.println(result);
		
*/
		String word = "I am learning java";
		String [] words =word.split(" ");
		
		for(String str:words) {
			for(int i=str.length()-1;i>=0;i--) {
				System.out.print(str.charAt(i));
			}
			System.out.print(" ");
		}
		
	}

}
