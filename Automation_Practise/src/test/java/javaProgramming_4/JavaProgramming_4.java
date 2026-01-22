package javaProgramming_4;

public class JavaProgramming_4 {

	public static void main(String[] args) {

/*	
		//prime number
		int num =10;
		if(num>1) {
			for(int i=2;i<num;i++) {
				if(num%2==0) {
					System.out.println("Not prime");
					return;
				}
			}
			System.out.println("prime");
		}
		else {
			System.out.println("Not prime");
		}
		

		
		// print even or odd
		for(int i=2;i<=10;i++) {
			if(i%2==0) {
				System.out.println(i);
			}
				
		}
		System.out.println("---------------------");
		for(int i=1;i<=10;i++) {
			if(i%2!=0) {
				System.out.println(i);
			}
		}
		

		//piramid
		int num=5;
		for(int i=1;i<=num;i++) {
			for(int j=num-i;j>=1;j--) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print(k+" ");
			}
			System.out.println();
		}
		

		// right triangle
		int num =5;
		for(int i=1;i<=num;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		
*/
		//sum of number
		int num =23;
		int count =0;
		while(num!=0) {
			count =count+ (num%10);
			num=num/10;
		}
		System.out.println(count);
		
	}
	}
