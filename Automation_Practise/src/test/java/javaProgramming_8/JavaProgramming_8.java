package javaProgramming_8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JavaProgramming_8 {

	public static void main(String[] args) {

/*
		String word = "Hi! How are you?";
		String arr [] = word.split(" ");
		
		Map<String, Integer> map = new HashMap<>();
		
		for(String st: arr) {
			map.put(st, map.getOrDefault(st, 0)+1);
		}
	
		System.out.println(map);
		

		
		int arr [] = {2,4,7,1,10,6};
		
		
		int evenDigit =0;
		int oddDigit = 0;
		
		for(int i:arr) {
			if(i%2==0) {
				evenDigit++;
			}
			else {
				oddDigit++;
			}
		}
		
		System.out.println("Total even digit: " + evenDigit);
		System.out.println("Total odd digit: " + oddDigit);
		

		
		int num =5;
		for(int i=num;i>=1;i--) {
			for(int j=1;j<=num-i;j++) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		
*/
		int arr [] [] = {
				{2,2,3},
				{ 20, 30, 10, 7, 10},
				{ 20, 0, 60, 0, 1000}
				};
		int max = arr[0] [0];
		int min = arr[0][0];
		
		for(int [] row: arr) {
			for(int i: row) {
				if(i>max) {
					max=i;
				}
				if(i<min) {
					min=i;
				}
			}
		}
				
		System.out.println(max);
		System.out.println(min);
	}

}
