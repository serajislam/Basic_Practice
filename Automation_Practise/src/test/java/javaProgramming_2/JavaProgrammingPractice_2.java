package javaProgramming_2;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSourceType;

public class JavaProgrammingPractice_2 {

	public static void main(String[] args) {

/*
		String arr[] = { "java", "python", "c", "", "", "java"," ","PYTHON" };
		
		Set<String> set = new LinkedHashSet<>();
		Set<String> print = new LinkedHashSet<>();
		
		for(String str :arr) {
			String st =str.trim().toLowerCase();
			if(st==null || st.isEmpty()) {
				continue;
			}
			if(!set.add(st)) {
				if(print.add(st)) {
					System.out.println(st);
				}
			}
		}

		int a=100;
		int b=40;
		int c=30;
		
		if(a>b && a>c) {
			System.out.println("a is largest number: "  +  a);
		}
		else if(b>a && b>c) {
			System.out.println("b is largest number: "  +  b);
		}
		else
			System.out.println("c is largest number: "  +  c);
			

		int num=232;
		int org=num;
		int result =0;
		
		while(num!=0) {
			result=result*10 + num%10;
			num=num/10;
		}
		
		if(result==org) {
			System.out.println("Palindrome");
		}
		else
			System.out.println("Not Palindrome");


		int rev =123;
		while(rev!=0) {
			System.out.print(rev%10);
			rev=rev/10;
		}
		

		int num =234;
		int result =0;
		
		while(num!=0) {
			result=result*10 + num%10;
			num=num/10;
		}
		System.out.println(result);
	

		String rev = "hello";
		for(int i=rev.length()-1;i>=0;i--) {
			System.out.print(rev.charAt(i));
		}
		
*/
		String rev = "hello";
		String result = "";
		char ch [] = rev.toCharArray();
		int len = ch.length;
		
		for(int i=len-1;i>=0;i--) {
			result=result+ch[i];
		}
		
		System.out.println(result);
	}

}
