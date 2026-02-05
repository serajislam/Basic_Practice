package javaProgramming_2;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSourceType;

public class JavaProgrammingPractice_2 {

	public static void main(String[] args) {

/*

		String arr [] = { "java", "python", "c", "", "", "Java","C","  ", "PYTHON","C++","C#" };
		
		Set<String> set = new HashSet<String>();
		Set<String> printDuplicate = new HashSet<String>();
		
		for(String str:arr) {
			String st =str.toLowerCase().trim();
			
			if(st==null || st.isEmpty()) {
				continue;
			}
			if(!set.add(st)) {
				if(printDuplicate.add(st)) {
					System.out.println(st);
				}
			}
	}
		


		String arr [] = { "java", "python", "c", "", "", "Java","C","  ", "PYTHON","C++","C#" };
		System.out.println("Before removing duplicate: " + Arrays.toString(arr));
		
		Set<String> set = new LinkedHashSet<String>();
		
		
		for(String st:arr) {
			String str =st.toLowerCase().trim();
			if(str==null || str.isEmpty()) {
				continue;
			}
			if(set.add(str)) {
				System.out.println(str);
			}
		}
		
		System.out.println("After removing duplicate: " + set);
		

		int a=200;
		int b=60;
		int c=30;
		
		if(a>b && a>c) {
			System.out.println("a is greater " + a);
		}
		else if(b>a && b>c ) {
			System.out.println("b is greater " + b);
		}
		else
			System.out.println("c is greater " + c);
			

		
		int pal =323;
		int org=pal;
		int result =0;
		
		while(pal!=0) {
			result= result*10 + pal%10;
			pal=pal/10;
		}
		
		if(org==result) {
			System.out.println("Palindrome");
		}
		else
			System.out.println("Not Palindrome");
			

		int rev =345;
		while(rev!=0) {
			System.out.print(rev%10);
			rev=rev/10;
		}


		int rev =345;
		int result =0;
		while(rev!=0) {
			result= result*10 +rev%10;
			rev=rev/10;
		}
		
		System.out.println(result);
		

		String rev ="hello";
		String result ="";
		
		char ch []  =rev.toCharArray();
		int len =ch.length;
		for(int i=len-1;i>=0;i--) {
			result=result+ch[i];
		}
		System.out.println(result);
		
*/
		String rev ="hello";
		for(int i=rev.length()-1;i>=0;i--) {
			System.out.print(rev.charAt(i));
		}
		
	}

}
