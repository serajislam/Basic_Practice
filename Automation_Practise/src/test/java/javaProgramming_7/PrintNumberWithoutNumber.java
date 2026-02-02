package javaProgramming_7;

public class PrintNumberWithoutNumber {

	public static void main(String[] args) {
		
		int one = "A".length();
		int ten = "AAAAAAAAAA".length();
		int hundred =ten*ten;
		
		for(int i=one;i<=hundred;i++) {
			System.out.println(i);
		}

	}

}
