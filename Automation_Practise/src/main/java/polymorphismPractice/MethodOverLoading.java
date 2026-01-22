package polymorphismPractice;

public class MethodOverLoading {

	public static void main(String[] args) {
		
		MethodOverLoading mol = new MethodOverLoading();
		mol.addition();
		mol.addition(20, 30);
		mol.addition(100, 250, 30);
		mol.addition("Satveek", "Islam");
		

	}
	
	int a =10;
	int b =10;
	int c =a+b;
	
	public void addition() {
		System.out.println(c);
		
	}
	
	public void addition(int a,int b) {
		System.out.println(a+b);
		
	}
	
	public void addition(int a,int b, int c) {
		System.out.println(a+b+c);
	
	}
	
	public void addition(String a, String b) {
		System.out.println(a +" " +" " +b);
	
	}
	
	

}
