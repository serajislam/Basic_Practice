package javaProgramming_4;

public class Pyramid {

	public static void main(String[] args) {
		
		int pyramid=5;
		for(int i=1;i<=pyramid;i++) {
			for(int j=pyramid-i;j>=1;j--) {
				System.out.print(" ");
			}
			
			for(int k=1;k<=i;k++) {
				System.out.print("* ");
			}
			System.out.println();
			
		}
			
	}

}
