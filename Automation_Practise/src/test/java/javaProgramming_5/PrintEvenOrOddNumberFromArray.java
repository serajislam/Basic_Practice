package javaProgramming_5;

import java.util.ArrayList;

public class PrintEvenOrOddNumberFromArray {

	public static void main(String[] args) {
		
		int a [] = {1,5,7,4,68,10,9};
		
		ArrayList<Integer> even = new ArrayList<Integer>();
		ArrayList<Integer> odd = new ArrayList<Integer>();
		
		for(int num:a) {
			if(num%2==0) {
				even.add(num);
			}
			else {
				odd.add(num);
			}
		}
		
		System.out.println(even);
		System.out.println("-----------");
		System.out.println(odd);
		
		
	}

}
