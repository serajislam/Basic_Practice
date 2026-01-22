package javaProgramming_2;

import java.util.HashSet;
import java.util.Set;

public class JavaProgrammingPractice_2 {

	public static void main(String[] args) {

/*
		//duplicate element in string array
		String [] arr= {"java","Python","JAVA","C++","Java", "Python", " ", "", ""};
		
		Set<String> set = new HashSet<String>();
		Set<String> printDuplicate = new HashSet<String>();
		int count =0;
		
		for(String st:arr) {
			if(st.isEmpty() || st==null) {
				continue;
			}
			String str =st.toLowerCase();
			if(!set.add(str)) {
				if(printDuplicate.add(str)) {
					System.out.println(str);
					count++;
				}
			}
		}
		System.out.println(count);
		

		
		//largest of 3 number
		int a=50;
		int b=40;
		int c=30;
		
		if(a>b && a>c) {
			System.out.println("a is largest number: " + a);
		}
		else if(b>a && b>c) {
			System.out.println("b is largest number: " + b);
		}
		else
			System.out.println("c is largest number: " + c);
		

		// palindrom number
		int pal =323;
		int orgPal =pal;
		int palCount =0;
		while(pal!=0) {
			palCount=palCount*10 + pal%10;
			pal=pal/10;
		}
		
		if(orgPal ==palCount) {
			System.out.println("Palindrome");
		}
		else
		System.out.println("Not Palindrome");
		

		
		// reverse number 1
		int rev =123;
		while(rev!=0) {
			System.out.print(rev%10);
			rev=rev/10;
		}
		

		
		// reverse number 2
		int rev =456;
		int count=0;
		while(rev!=0) {
			count=count*10 + rev%10;
			rev=rev/10;
		}
		
		System.out.println(count);
		

		
		//reverse string 1
		String rev= "Hello";
		for(int i=rev.length()-1;i>=0;i--) {
			System.out.print(rev.charAt(i));
		}
		
*/
		
		//reverse string 2
		String rev= "Hello";
		String revCount= "";
		char ch [] = rev.toCharArray();
		int len =ch.length;
		for(int i= len-1;i>=0;i--) {
			revCount=revCount+ch[i];
		}
		
		System.out.println(revCount);
		
	}

}
