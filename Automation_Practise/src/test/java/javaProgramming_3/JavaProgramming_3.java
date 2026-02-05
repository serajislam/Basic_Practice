package javaProgramming_3;

import java.util.HashSet;
import java.util.Set;

public class JavaProgramming_3 {

	public static void main(String[] args) {
/*

		String dup ="hello";
		
		Set<Character> set = new HashSet<Character>();
		Set<Character> print = new HashSet<Character>();
		
		
		for(char ch: dup.toCharArray()) {
			if(!set.add(ch)) {
				if(print.add(ch)) {
					System.out.println(ch);
				}
				
			}
		}
		
		

		String pal ="mom";
		String org =pal;
		String result ="";
		
		char ch [] = pal.toCharArray();
		int len =ch.length;
		
		for(int i=len-1;i>=0;i--) {
			result=result+ch[i];
		}
		
		if(org.equals(result)) {
			System.out.println("Palindrom");
		}
		else
			System.out.println("Not Palindrom");
		

		String junk = "Hello&^%$#$%^&*( world}{|}|";
		
		for(int i=0;i<junk.length();i++) {
			char ch =junk.charAt(i);
			if(Character.isLetterOrDigit(ch) || ch == ' ') {
				System.out.print(ch);
			}
		}
		

		String space = "  Hello      world   ";
		for(int i=0;i<space.length();i++) {
			char ch =space.charAt(i);
			if(ch !=' ') {
				System.out.print(ch);
			}
		}
		
*/
		String input ="sr nm";
		input=input.toLowerCase();
		boolean found = false;
		
		for(char ch: input.toCharArray()) {
			if(ch=='a' || ch =='e' || ch=='i' || ch=='o' || ch=='u') {
				System.out.println(ch);
				found=true;
				
			}
		}
		
		if(!found) {
			for(char ch:input.toCharArray()) {
				if(ch>='a' && ch<='z') {
					System.out.println(ch);
					
				}
			}
		}
		
	}
	
	

}
