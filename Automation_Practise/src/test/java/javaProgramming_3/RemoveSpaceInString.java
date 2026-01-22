package javaProgramming_3;

public class RemoveSpaceInString {

	public static void main(String[] args) {
		
		
		// using third variable
		String orgString = " Hello,  i am String with space    "; 
		String result = ""; 
		for(int i=0;i<orgString.length();i++) {
			if(orgString.charAt(i) !=' ') {
				result+= orgString.charAt(i);
			}
			
		}
		System.out.println("Before removeing : " + orgString);
		System.out.println(result);
		System.out.println("------------------------------------");
		
		
		//no third variable
		
		String st = "Hello   world  ";
		for(int i =0;i<st.length();i++) {
			if(st.charAt(i) != ' ') {
				System.out.print(st.charAt(i));
			}
		}

	}

}
