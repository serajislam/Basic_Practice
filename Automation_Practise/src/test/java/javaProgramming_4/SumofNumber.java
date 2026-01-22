package javaProgramming_4;

public class SumofNumber {

	public static void main(String[] args) {
		
		int sum =234;
		int sumCount =0;
		while(sum>0) {
			sumCount=sumCount + (sum%10);
			sum=sum/10;
		}
		System.out.println(sumCount);
	}

}
