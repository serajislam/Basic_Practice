package javaProgramming_7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class JavaProgramming_7 {

	public static void main(String[] args) {

/*
		int num=5;
		for(int i=num;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		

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
		

		ArrayList<Integer> arr = new ArrayList<Integer>(Arrays.asList(1,2,3,1,3,4));
		
		Set<Integer> set = new LinkedHashSet<Integer>(arr);
		
		ArrayList<Integer> result = new ArrayList<Integer>(set);
		System.out.println(result);
		
		
*/
		
		String str ="I am learning java";
		String st [] =str.split(" ");
		
		for(String word:st) {
			for(int i=word.length()-1;i>=0;i--) {
				System.out.print(word.charAt(i));
			}
			System.out.print(" ");
		}
		
	}

}
