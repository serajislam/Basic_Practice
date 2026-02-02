package javaProgramming_3;

import java.util.HashSet;
import java.util.Set;

public class JavaProgramming_3 {

	public static void main(String[] args) {

/*

		String dup =" I nterv   i  ew";
		dup=dup.trim().toLowerCase();
		int count =0;
		
		Set<Character> set = new HashSet<Character>();
		Set<Character> printDuplicate = new HashSet<Character>();
		
		for(char ch:dup.toCharArray()) {
			if(ch !=' ') {
				if(!set.add(ch)) {
					if(printDuplicate.add(ch)) {
						System.out.println(ch);
						count++;
					}
				}
			}
		}
		
		System.out.println(count);
		
		

		
		String pal ="moM";
		pal=pal.trim().toLowerCase();
		String org =pal;
		String result="";
		
		char ch [] =pal.toCharArray();
		int len =ch.length;
		
		for(int i=len-1;i>=0;i--) {
			result=result+ch[i];
		}
		
		
		if(org.equals(result)) {
			System.out.println("Palindrome");
		}
		else
			System.out.println("Not Palindrome");
			

		
		String junk= " Hello(*&^%$#$%^ world?{}";
		for(int i=0;i<junk.length();i++) {
			char ch = junk.charAt(i);
			if(Character.isLetterOrDigit(ch) || ch ==' ') {
				System.out.print(ch);
			}
		}
		

		String space = " Hello   world   ";
		System.out.println(space);
		
		for(int i=0;i<space.length();i++) {
			char ch =space.charAt(i);
			if(ch != ' ') {
				System.out.print(ch);
			}
		}
		
*/
		
		String input = "sr nm";
		int vowels =0;
		int consonant =0;
		
		boolean found =false;
		
		for(char ch:input.toCharArray()) {
			if(ch =='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
				System.out.println(ch);
				vowels++;
				found=true;
			}
			
		}
		if(found) {
			System.out.println(vowels);
		}
		
		
		if(!found) {
			for(char ch:input.toCharArray()) {
				if(ch>='a' && ch<='z') {
					System.out.println(ch);
					consonant++;
				}
			}
			System.out.println(consonant);
		}
		
			
		
	}
	

}
