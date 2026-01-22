package javaProgramming_3;

import java.util.HashSet;
import java.util.Set;

import org.apache.commons.io.FileSystemUtils;

public class JavaProgramming_3 {

	public static void main(String[] args) {

/*		
		//duplicate char in a string
		String dupChar = "Hello hello";
		dupChar=dupChar.toLowerCase();
		int count =0;

		Set<Character> set = new HashSet<Character>();
		Set<Character> printDuplicate = new HashSet<Character>();
		for(char ch :dupChar.toCharArray()) {
			if(!set.add(ch)) {
				if(printDuplicate.add(ch)) {
					System.out.print(ch);
					count++;
				}
				
			}
			
		}
		System.out.println();
		
		System.out.println(count);
		

		//palindrome string
		String pal = "hih";
		String org =pal;
		String result= "";
		
		char ch [] = pal.toCharArray();
		int len =ch.length;
		
		for(int i=len-1;i>=0;i--) {
			result=result+ch[i];
		}
	
		if(org.equalsIgnoreCase(result)) {
			System.out.println("Palindrom");
		}
		else
			System.out.println("Not Palindrom");
			
			

		//junk
		String junk = "Hello^%$#!@#$%  world|}{}}{";
		for(int i=0;i<junk.length();i++) {
			char ch = junk.charAt(i);
			if(Character.isLetterOrDigit(ch) || ch == ' ') {
				System.out.print(ch);
			}
		}
		

		//Space
		String space = "  I am string with space  ";
		for(int i=0;i<space.length();i++) {
			char ch =space.charAt(i);
			if(ch !=' ') {
				System.out.print(ch);
			}
		}
		
*/
		
		// vowels
		String vowels="sr";
		int vowelsCount =0;
		int conCount =0;
		boolean found =false;
		
		for(char ch:vowels.toCharArray()) {
			if(ch =='a' || ch=='e' || ch=='i' || ch== 'o' || ch=='u') {
				System.out.println(ch);
				vowelsCount++;
				found=true;
				
			}
			
		}
		if(found) {
			System.out.println(vowelsCount);
		}
		
		if(!found) {
			for(char ch:vowels.toCharArray()) {
				if(ch>='a' && ch<='z') {
					System.out.println(ch);
					conCount++;
				}
				
			}
			System.out.println(conCount);
		}
		
		
	}
	

}
