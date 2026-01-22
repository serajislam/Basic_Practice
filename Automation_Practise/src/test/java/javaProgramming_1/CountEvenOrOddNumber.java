package javaProgramming_1;

import java.util.Scanner;

public class CountEvenOrOddNumber {

	public static void main(String[] args) {

/*
		int number =5;
		
		if(number % 2==0) {
			System.out.println("Even number: " + number);
		}
		else {
			System.out.println("Odd number: " + number);
		}
*/		
		//taking from user
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter number");
		int number = sc.nextInt();
		if(number %2 ==0) {
			System.out.println("Even number");
		}
		else {
			System.out.println("Odd number");
		}

	}

}
