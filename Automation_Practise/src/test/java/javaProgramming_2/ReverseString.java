package javaProgramming_2;

public class ReverseString {

	public static void main(String[] args) {
		
		// using third variable
		String st = "hello";
		String rev ="";
		
		//convert st to char array
		char [] c =st.toCharArray();
		//length of c 
		int len =c.length;
		//running for loop
		for(int i=len-1;i>=0;i--) {
			rev =rev+c[i];
		}
		
		System.out.println(rev);
		System.out.println("-------------");
		
		//without third variable
		String str = "hi";
		for(int i=str.length()-1;i>=0;i--) {
			System.out.print(str.charAt(i));
		}
		
			
		
	}

}
