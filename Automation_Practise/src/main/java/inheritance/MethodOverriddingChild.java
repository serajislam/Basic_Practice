package inheritance;

public class MethodOverriddingChild extends MethodOverriddingParent {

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

	public void childClassOwnMeth() {
		String s = "Hello, from child class own method";
		System.out.println(s);

	}

	// super keyword exm for variable
	public void varOverridingAndSuperkeywordUses() {
		String colour = "White";
		System.out.println("I am from child class variable without using super keyword: " + colour);
		//if need to call parent class variable, use super keyword
		System.out.println("I am from parent class variable by using super keyword: " + super.colour);
	}

	// super keyword exm for method
	public void superKeywordExm() {
		
		int sp = 10;
		int sp1 = 100;
		int addSP = sp+sp1;
		System.out.println("I am from child class superKeyword addition " + addSP);
		super.superKeywordExm();
	}

}
