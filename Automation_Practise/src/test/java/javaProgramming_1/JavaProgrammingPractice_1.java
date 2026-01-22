package javaProgramming_1;

import java.util.Scanner;
import java.util.StringTokenizer;

public class JavaProgrammingPractice_1 {

	public static void main(String[] args) {

/*
		//count letter in a string
		String letter = "user name ";
		int count =0;
		if(letter ==null || letter.isEmpty()) {
			System.out.println(0);
			return;
		}
		for(char ch :letter.toCharArray()) {
			if(ch !=' ') {
				count++;
			}
		}
		System.out.println(count);


		//count digit in a number
		int digit =98765;
		int count=0;
		if(digit==0) {
			count =1;
		}
		else {
			while(digit!=0) {
				digit=digit/10;
				count++;
			}
			
		}
		System.out.println(count);
	
		
		//count even or odd number
		int input =20;
		if(input%2==0) {
			System.out.println("Even number: " + input);
		}
		else {
			System.out.println("odd number: " + input);
		}
		

		//count word in a string
		String word ="You can do it";
		word=word.trim();
		int count =1;
		if(word == null || word.isEmpty()) {
			System.out.println(0);
			return;
		}
		
		for(int i=0;i<word.length()-1;i++) {
			if(word.charAt(i) == ' ' && (word.charAt(i +1) != ' ')) {
				count++;
			}
		}
		System.out.println(count);
		
*/
		//swipping two number
		int a=10;
		int b=20;
		System.out.println("Before swipping a value : " +a);
		System.out.println("Before swipping b value : " +b);
		
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("After swipping a value : " +a);
		System.out.println("After swipping b value : " +b);
		
		
	}
	
	
	
}
