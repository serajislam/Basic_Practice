package javaProgramming_4;


public class JavaProgramming_4 {

	public static void main(String[] args) {

/*
		int num=8;
		if(num>1) {
			for(int i=2;i<num;i++) {
				if(num%i==0) {
					System.out.println("Not prime");
					return;
				}
			}
			System.out.println("prime");
		}
		else
			System.out.println("Not prime");
		
	
		
		
		for(int i=1;i<=10;i++) {
			if(i%2!=0) {
				System.out.println(i);
			}
		}
		

		int num=5;
		for(int i=1;i<=num;i++) {
			for(int j=num-i;j>=1;j--) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		

		int num=5;
		for(int i=1;i<=num;i++) {
			for(int k=1;k<=i;k++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
*/
		int num=56;
		int sum=0;
		
		while(num!=0) {
			sum=sum + (num%10);
			num=num/10;
		}
		System.out.println(sum);
		
	}
	}
