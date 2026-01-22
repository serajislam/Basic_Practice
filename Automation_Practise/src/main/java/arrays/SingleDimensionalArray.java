package arrays;

import java.util.Arrays;

public class SingleDimensionalArray{

	public static void main(String[] args) {
		
		//decalring array
		//approach 1: decalring array 
		int a[] = new int[5];
		//assing value into array
		a[0]= 5;
		a[1]= 10;
		a[2]= 15;
		a[3]= 20;
		a[4]= 25;
		
		//approach 2
		//decalring array and assing value into array
		int b [] = {30,35,40,45,50};
		
		//find size of array
		//System.out.println(b.length);
		
		//read single value from array
		//System.out.println(b[0]);
		
		// read all the value from array
		//first approach
		//System.out.println(Arrays.toString(b));
		//second approach
		/*
		for(int i=0;i<5;i++) {
			System.out.println(b[i]);
		}
		*/
		
		//third approach
		/*		
		for(int i=0;i<b.length;i++) {
			System.out.println(b[i]);
		}
		*/
		
		//recomemded for loop to used in array
		//enhance/each for loop
		for(int i:b) {
			System.out.println(i);
		}
		

	}

}
