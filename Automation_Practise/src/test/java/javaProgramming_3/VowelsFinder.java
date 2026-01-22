package javaProgramming_3;

public class VowelsFinder {

	public static void main(String[] args) {
		
		String str ="hll";
		str =str.toLowerCase();
		boolean found =false;
		
		for(int i=0;i<str.length();i++) {
			char ch =str.charAt(i);
			if(ch == 'a' || ch=='e' ||ch == 'i' ||ch=='o'||ch=='u' ) {
				System.out.println(ch + " is a vowel");
				found=true;
			}			
		}
		
		if(!found) {
			for(int i=0;i<str.length();i++) {
				char ch = str.charAt(i);
				if(ch >= 'a' && ch<='z') {
					System.out.println(ch  + " is a consonant");
					
				}
			}
		}
		
				
/*
	//vowels
		String vowels ="hl";
		int vowelsCount =0;
		int consonantCount =0;
		boolean found =false;
		
		for(char ch :vowels.toCharArray()) {
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
				System.out.println(ch);
				vowelsCount++;
				found=true;
			}
			
		}
		if(found) {
			System.out.println(vowelsCount);
		}
		
		else {
			for(char ch:vowels.toCharArray()) {
				if(ch>='a' && ch<='z') {
					System.out.println(ch);
					consonantCount++;
					
				}
			}
			System.out.println(consonantCount);
		}
		
			
*/
	}

}
