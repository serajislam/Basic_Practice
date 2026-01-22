package javaProgramming_1;

import java.util.StringTokenizer;

public class CountWordInString {

	public static void main(String[] args) {

/*
		
		//approch 1
		String count = "Hello";
		StringTokenizer st = new StringTokenizer(count);
		System.out.println(st.countTokens());
		
*/
		
		//approach 2
		
		String st ="  hello      hello   ";
		int count = 0;
		
		if(st==null ||st.isEmpty()) {
			System.out.println(0);
			return;
		}
		
		for(int i=0;i<st.length()-1;i++) {
			if(st.charAt(i) == ' ' && (st.charAt(i +1) != ' ')) {
				count++;
			}
		}
		System.out.println(count);
/*	
		String word = " hello hello worold";
		int count = 0;

		for (int i = 0; i < word.length(); i++) {
		    if (word.charAt(i) != ' ' && (i == 0 || word.charAt(i - 1) == ' ')) {
		        count++;
		    }
		}
		System.out.println(count);
*/
	}

}
