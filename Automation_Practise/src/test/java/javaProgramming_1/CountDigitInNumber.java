package javaProgramming_1;

import java.util.Scanner;

public class CountDigitInNumber {

	public static void main(String[] args) {

/*
		//approach 1
		int num = 2349;
		int len = String.valueOf(num).length();
		System.out.println(len);

*/	

/*
		//approach 2
		//below logic will work for string or int
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		String lenth = sc.next();
		int len = lenth.length();
		System.out.println("Digit: " +len);


		
		//approach 3
		int num=12097;
		int count=0;
		if(num==0) {
			count =1;
		}
		else {
			while(num!=0) {
				num=num/10;
				count++;
			}
		}
		System.out.println(count);
		
*/
		
		int digit = 23456;

		// Convert to String and get length in one line
		System.out.println(String.valueOf(Math.abs(digit)).length());
	}
	
	

}
