package javaProgramming_3;

import java.util.HashSet;
import java.util.Set;

import org.apache.commons.io.FileSystemUtils;

public class JavaProgramming_3 {

	public static void main(String[] args) {

/*

		String dupChar = "Hi! How are you?";
		dupChar=dupChar.toLowerCase().trim();
		int count =0;
		
		Set<Character> set = new HashSet<Character>();
		Set<Character> printDuplicate = new HashSet<Character>();
		
		for(char ch : dupChar.toCharArray()) {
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
		

		String junk ="Hello&^%$##$% How   (*are><? you)(&|";
		for(int i=0;i<junk.length();i++) {
			char ch =junk.charAt(i);
			if(Character.isLetterOrDigit(ch) || ch==' ') {
				System.out.print(ch);
			}
		}

		String space =" String with space      ";
		for(int i=0;i<space.length();i++) {
			char ch = space.charAt(i);
			if(ch!=' ') {
				System.out.print(ch);
			}
		}
		
*/
		String input ="sr nm";
		int vowelsCount=0;
		int consCount=0;
		boolean found = false;
		for(char ch: input.toCharArray()) {
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
				System.out.println(ch);
				vowelsCount++;
				found =true;
			}
		}
		if(found) {
			System.out.println(vowelsCount);
		}
		
		if(!found) {
			for(char ch:input.toCharArray()) {
				if(ch>='a' && ch<='z') {
					System.out.println(ch);
					consCount++;
				}
			}
			System.out.println(consCount);
		}
		
	}
	

}
