package javaProgramming_8;


public class JavaProgramming_8 {

	public static void main(String[] args) {

/*
		int arr [] = {2,4,7,1,10,6};
		int even =0;
		int odd =0;
		for(int i:arr) {
			if(i%2==0) {
				even++;
			}
			else {
				odd++;
			}
		}
		
		System.out.println(even);
		System.out.println(odd);
		

		int num=5;
		for(int i=num;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
		
*/
		int num=5;
		for(int i=num;i>=1;i--) {
			for(int j=1;j<=num-i;j++) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print(k+ " ");
			}
			System.out.println();
		}

	}

}
