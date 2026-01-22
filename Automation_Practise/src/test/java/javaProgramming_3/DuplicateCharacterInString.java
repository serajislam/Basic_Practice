package javaProgramming_3;

import java.util.HashSet;
import java.util.Set;

public class DuplicateCharacterInString {

	public static void main(String[] args) {
		
		String dup = "";
		
		if (dup == null || dup.isEmpty()) {
		    System.out.println("no duplicate char");
		    return;
		}
		
		boolean found= false;
		 Set<Character> hs = new HashSet<Character>();
		 Set<Character> printedDuplicates = new HashSet<>();
		 
		 for(char ch:dup.toCharArray()) {
			 
			 if(!hs.add(ch)) {
				 if(printedDuplicates.add(ch)) {
					 System.out.println(ch);
					 found=true;
				 }			 
			 }
		 }
		 if(!found) {
			 System.out.println("no duplicate char");
		 }
		 
	}

}
