package javaProgramming_6;

public class CountOccuranceOfChraterInString {

	public static void main(String[] args) {
		
		String str ="I am learning java";
		int count =0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i) == 'a') {
				
				//just to print. 
				System.out.print(str.charAt(i));
				
				count++;
			}
			
		}
		System.out.println();
		System.out.println(count);

	}

}
