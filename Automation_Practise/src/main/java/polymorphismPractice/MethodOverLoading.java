package polymorphismPractice;

public class MethodOverLoading {

	public static void main(String[] args) {
		
		MethodOverLoading  mo = new MethodOverLoading();
		mo.addition();
		mo.addition(20.9, 50.50);
		mo.addition(50, 10.90);
		mo.addition(20, 50);
		
		
		

	}
	
	
	int a =10;
	int b=20;
	int c = a+b;
	
	public void addition() {
		System.out.println(c);
	}
	
	public void addition(int a,int b) {
		int c=a+b;
		System.out.println(c);
	}
	
	public void addition(double a,double b) {
		double c=a+b;
		System.out.println(c);
	}
	
	public void addition(int a,double b) {
		double c=a+b;
		System.out.println(c);
	}
	
	

}
