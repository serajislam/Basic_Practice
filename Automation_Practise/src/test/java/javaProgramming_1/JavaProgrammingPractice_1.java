package javaProgramming_1;

import java.util.Scanner;
import java.util.StringTokenizer;

public class JavaProgrammingPractice_1 {

	public static void main(String[] args) {

/*
		String word = "hello";
		int count =0;
		for(char ch:word.toCharArray()) {
			if(ch!=' ') {
				count++;
			}
		}
		System.out.println(count);
		

		int num =345;
		int count =0;
		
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
		

		int num =5;
		if(num%2==0) {
			System.out.println("even");
		}
		else
			System.out.println("odd");
			

		
		String word = "Hi! How are you?";
		word=word.toLowerCase().trim();
		int count=1;
		
		for(int i=1;i<word.length()-1;i++) {
			if(word.charAt(i) == ' ' && (word.charAt(i)+1 !=' ')) {
				count++;
			}
		}
		System.out.println(count);
		
*/
		int a=10;
		int b=20;
		System.out.println("Before swipping: " + a);
		System.out.println("Before swipping: " + b);
		
		a=a+b; //30
		b=a-b; //10
		a =a-b; //20
		
		System.out.println("After swipping: " + a);
		System.out.println("After swipping: " + b);
		
		
	}

}
