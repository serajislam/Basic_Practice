package javaProgramming_3;

public class RemoveJunkOrSpecialCharectarInString {

	public static void main(String[] args) {
		
		//third variable
		String str = "Alpha-Beta; Gamma? (Delta)  @$#%&^>^<";
		String result = " ";
		
		for(int i=0;i<str.length();i++) {
			char c =str.charAt(i);
			if(Character.isLetterOrDigit(c) || c == ' ') {
				result += c;
			}
		}
		System.out.println(result);
		System.out.println("-------------------");
		
		//no third variable		
		String st = "He@ll#o! 123$%^&* W@orld";
		for(int i=0;i<st.length();i++)
		{
			char ch =st.charAt(i);
			if(Character.isLetterOrDigit(ch) || ch == ' ') {
				System.out.print(ch);
			}
			
		}

	}

}
