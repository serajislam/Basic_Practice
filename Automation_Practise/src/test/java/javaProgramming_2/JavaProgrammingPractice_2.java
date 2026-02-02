package javaProgramming_2;

import java.util.HashSet;
import java.util.Set;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSourceType;

public class JavaProgrammingPractice_2 {

	public static void main(String[] args) {


/*
		String arr[] =  { " apple", "orange","Apple","", "   ", "", "Banana","Orange  "};
		
		Set<String> set = new HashSet<String>();
		Set<String> printDuplicate = new HashSet<String>();
		
		for(String str:arr) {
			String st =str.trim().toLowerCase();
			if(st== null || st.isEmpty()) {
				continue;
			}
			
			if(!set.add(st)) {
				if(printDuplicate.add(st)) {
					System.out.println(st);
				}
			}
		}
		
		

		
		int num =323;
		int pal =num;
		int count=0;
		
		while(num!=0) {
			count=count*10 + num%10;
			num=num/10;
		}
		
		if(pal==count) {
			System.out.println("Palindrome");
		}
		
		else
			System.out.println("Not Palindrome");
			

		int rev =123;
		while(rev!=0) {
			System.out.print(rev%10);
			rev=rev/10;
		}
		

		int num = 567;
		int rev =0;
		while(num!=0) {
			rev =rev*10 + num%10;
			num=num/10;
		}
		
		System.out.println(rev);
		
		

		String rev = "hello";
		for(int i=rev.length()-1;i>=0;i--) {
			System.out.print(rev.charAt(i));
		}
		
*/
		
		String rev = "hello";
		String res = "";
		
		char ch [] = rev.toCharArray();
		int len =ch.length;
		for(int i=len-1;i>=0;i--) {
			res=res+ch[i];
		}
		System.out.println(res);
		
	}

}
