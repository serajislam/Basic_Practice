package javaProgramming_3;

import java.util.HashSet;
import java.util.Set;

public class JavaProgramming_3 {

	public static void main(String[] args) {

/*
		String dup = "interview";
		
		Set<Character> set = new HashSet<>();
		Set<Character> print = new HashSet<>();
		
		for(char ch: dup.toCharArray()) {
			if(ch !=' ') {
				if(!set.add(ch)) {
					if(print.add(ch)) {
						System.out.println(ch);
					}
				}
			}
		}
		

		String pal = "mom";
		String org=pal;
		String result ="";
		
		char ch []= pal.toCharArray();
		int len = ch.length;
		
		for(int i=len-1;i>=0;i--) {
			result=result+ch[i];
		}
		
		if(result.equals(org)) {
			System.out.println("Palindrome: "  + result);
		}
		else
			System.out.println("Not Palindrome: "  + result);
			

		

		String junk = "%^&Hello@@#$%^ #world|}{}}{";
		
		for(int i=0;i<junk.length();i++) {
			char ch = junk.charAt(i);
			if(Character.isLetterOrDigit(ch) || ch ==' ') {
				System.out.print(ch);
			}
			
		}
		

		String space = " String with  space   ";
		System.out.println(space);
		System.out.println("------------------------");
		
		System.out.println("After removing");
		for(int i=0;i<space.length();i++) {
			char ch = space.charAt(i);
			if(ch!= ' ') {
				System.out.print(ch);
			}
		}
*/
		
		String input = "user name";
		int vowels =0;
		
		for(char ch:input.toCharArray()) {
			if(ch == 'a' || ch =='e' || ch=='i' || ch =='o' || ch=='u') {
				System.out.print(ch +  " , ");
				vowels++;
			}
			
		}
		System.out.println();
		
		System.out.println(vowels);
	}
}
