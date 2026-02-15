package javaProgramming_3;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class JavaProgramming_3 {

	public static void main(String[] args) {

/*	
		String dup = "hello";
		
		Set<Character> set = new LinkedHashSet<>();
		Set<Character> printDuplicate = new LinkedHashSet<>();
		
		for(char ch:dup.toCharArray()) {
			if(!set.add(ch)) {
				if(printDuplicate.add(ch)) {
					System.out.println(ch );
				}
			}
		}
		

		String pal = "mam";
		String org=pal;
		String result ="";
		char ch [] = pal.toCharArray();
		int len =ch.length;
		
		for(int i=len-1;i>=0;i--) {
			result=result+ch[i];
		}
		
		if(org.equals(result)) {
			System.out.println("Palindrome: " + org);
		}
		else
			System.out.println("Not Palindrome: " + org);
			

		String junk ="Hello&^%$!@#$%^ world|}";
		for(int i=0;i<junk.length();i++) {
			
			char ch = junk.charAt(i);
			if(Character.isLetterOrDigit(ch) || ch ==' ') {
				System.out.print(ch);
			}
			
		}
		

		String space = " I am  with space  ";
		space =space.trim();
		for(int i=0;i<space.length();i++) {
			char ch =space.charAt(i);
			if(ch !=' ') {
				System.out.print(ch);
			}
			
			
*/
		String input = "sr nm";
		boolean found =false;
		int vowel=0;
		int con=0;
		
		for(char ch:input.toCharArray()) {
			if(ch=='a'  || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
				System.out.println(ch + " ");
				vowel++;
				found=true;
				
			}
			
		}
		
		if(found) {
			System.out.println(vowel);
		}
		else {
			for(char ch:input.toCharArray()) {
				if(ch>='a' && ch<='z') {
					System.out.println(ch);
					con++;
				}
			}
			System.out.println(con);
		}
		
		
		
		
		}
		
	
}
