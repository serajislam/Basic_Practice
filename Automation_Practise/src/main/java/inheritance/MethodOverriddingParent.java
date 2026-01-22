package inheritance;

public class MethodOverriddingParent {

	public void methoverridingExm1() {
		int a = 10;
		int b = 20;
		int addExm1 = a + b;
		System.out.println("I am in MethodOverriddingParent class Exm1 " + addExm1);

	}

	public void methoverridingExm2() {
		int c = 10;
		int d = 20;
		int addExm2 = c + d;
		System.out.println("I am in MethodOverriddingParent class Exm2 " + addExm2);

	}

	public void parentClassOwnMeth() {
		int c = 10;
		int d = 20;
		int addPOwnMeth = c + d;
		System.out.println("I am in MethodOverriddingParent class own meth " + addPOwnMeth);

	}

	// super keyword exm for variable
	String colour = "Black";

	// super keyword exm for method
	public void superKeywordExm() {
		int a = 50;
		int b = 10;
		int c= a-b;
				
		System.out.println("I am from parent class superKeywordExm substraction : " + c);
	}

}
