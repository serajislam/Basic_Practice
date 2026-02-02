package javaProgramming_1;

import java.util.Scanner;
import java.util.StringTokenizer;

public class JavaProgrammingPractice_1 {

	public static void main(String[] args) {

/*
		String word = "Hello";
		int count =0;
		
		for(char ch:word.toCharArray()) {
			if(ch!= ' ') {
				count++;
			}
		}
		System.out.println(count);
		

		int num =765;
		int count =0;
		
		if(num ==0) {
			count =1;
		}
		
		else {
			while(num!=0) {
				num=num/10;
				count++;
			}
		}
		
		System.out.println(count);
		

		int num =30;
		
		if(num%2==0) {
			System.out.println("even no");
		}
		else
			System.out.println("odd no");
			
*/
		String word ="Hi! how are you?";
		int count =1;
		
		for(int i=1;i<word.length()-1;i++) {
			if(word.charAt(i) ==' ' && (word.charAt(i)+1 != ' ')) {
				count++;
			}
		}
		System.out.println(count);
		
	}

}
