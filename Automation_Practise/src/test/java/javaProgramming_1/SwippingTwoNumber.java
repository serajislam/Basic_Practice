package javaProgramming_1;

public class SwippingTwoNumber {

	public static void main(String[] args) {
		int a=20;
		int b=30;
		
		System.out.println("Before Swipping value of a: " + a);
		System.out.println("Before Swipping value of b: " + b);
		
		a=a+b; //a+b = 50. storing into a. new value a=50
		b=a-b; //a-b = 50-30=20. storing into b. new value b=20
		a=a-b; //a-b = 50-20=30. storing into a. new value a=30
		System.out.println("----------------------------");
		System.out.println("After Swipping value of a: " + a);
		System.out.println("After Swipping value of b: " + b);

	}

}
