package javaProgramming_1;

import java.util.Scanner;

public class CountCharInString {

	public static void main(String[] args) {
		
/*
		//Approach 1
		Scanner sc = new Scanner(System.in);
		System.out.println("Eneter a sting");
		String st = sc.next();
		System.out.println(st.length());
*/
		
/*	
		//Approach 2
		String st = "Hello  ";
		int count = 0;
		for(int i=0;i<st.length();i++) {
			
			//remove space
			if(st.charAt(i) != ' ') {
				count=count+1;
			}
		}
		System.out.println(count);

		
		
		
		//Approach 3		
		String st ="  Hello   ";
		int count=0;
		for(char c:st.toCharArray()) {
			if(c!= ' ') {
				count=count +1;
			}
		}
		System.out.println(count);
		
*/
		String st ="Hello";
		int count =st.replace(" ", " ").length();
		System.out.println(count);
		
	}

}


