package javaProgramming_3;

public class PalindromeString {

	public static void main(String[] args) {
		
		String str = "MADAM";
		String org_str = str;
		
		String rev = "";
		char[] a = str.toCharArray();
		int len = a.length;

		for (int i = len - 1; i >= 0; i--) {
			rev = rev + a[i];
		}
		
		if (org_str.equalsIgnoreCase(rev)) {
			System.out.println("Palindrome string ");
		} else {
			System.out.println("Not Palindrome string ");
		}
	}
}