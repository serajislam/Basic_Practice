package javaProgramming_2;

import java.util.HashSet; 
import java.util.Set; 
import java.util.TreeSet; 
public class DuplicateElementInStringArray {

	public static void main(String[] args) {

		String sArray[] = { "java", "python", "c", "", "", "java" };
		
		Set<String> hset = new HashSet<>();
		Set<String> printedDuplicates = new HashSet<>();
		boolean found=false;
		
		for (String s : sArray) {
			
			String ignoreCase = s.toLowerCase().trim();
			
			if(s==null || s.isEmpty()) {
				continue;
			}			
			if (!hset.add(ignoreCase)) {
				if(printedDuplicates.add(ignoreCase)) {
					System.out.println(ignoreCase);
					found=true;
				}
			}
			
		}
		if(!found) {
			System.out.println("No duplicate found");
		}
		
		
		
		//duplicate element in string array
				String [] arr= {"java","Python","JAVA","C++","Java", "Python", " ", "", ""};
				
				Set<String> set = new HashSet<String>();
				Set<String> printDuplicate = new HashSet<String>();
				int count =0;
				
				for(String st:arr) {
					String str =st.toLowerCase().trim();
					
					if(st.isEmpty() || st==null) {
						continue;
					}
					
					if(!set.add(str)) {
						if(printDuplicate.add(str)) {
							System.out.println(str);
							count++;
						}
					}
				}
				System.out.println(count);
				
	}

}