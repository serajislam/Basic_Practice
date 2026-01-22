package javaProgramming_2;

public class ReverseNumber {

	public static void main(String[] args) {
		
		//using third variable
		int num =1234;
		int temp =0;
		while(num !=0) {
			temp=temp *10 + num%10;
			num=num/10;
		}
		System.out.println(temp);
		System.out.println("-------");
		
		//without third variable
		int rev=4321;
		while(rev>0) {
			System.out.print(rev%10);
			rev=rev/10;
		}

}
}
