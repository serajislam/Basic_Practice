package javaProgramming_2;

public class LargestOf3Number {

	public static void main(String[] args) {
		
		
		
		//Approach 1: Using If-Else If-Else statements (Standard Conditional Logic)
		// -----------------------------------------------------------------------------------
		int a =200; 
		int b=600;
		int c= 5000;
		
		if(a>b && a>c) { 
			System.out.println("a value =  " + a + " And a is largest number"); 
		}
		else if(b>a && b>c) {
			System.out.println("b value  = " + b + " And b is largest number");
			
		}
		else {
			System.out.println("c value = " + c + " And c is largest number");
		}
		
		System.out.println("____________________________________________________" );
		

	} 

} 