package polymorphismPractice;

public class MethodOverriddeChildAndMain extends MethodOverriddeParent{

	public static void main(String[] args) {
		
		MethodOverriddeChildAndMain m = new MethodOverriddeChildAndMain();
		m.methodOverriddeExm1();
		m.methodOverriddeExm2();
		m.methodoverrideChildClassOwnMethod();
		m.superKeywardExm();
		m.thisAndSuperkeywordUsage();

	}
	
	
	String colour = "White";
	public void thisAndSuperkeywordUsage() {
		System.out.println(colour);
		System.out.println(super.colour);
	}
	
	
	public void methodoverrideChildClassOwnMethod() {
		System.out.println("I am methodoverrideChildClassOwnMethod");
	}
	
	
	public void methodOverriddeExm1() {
		System.out.println("I am methodOverriddeExm1");
	}
	
	public void methodOverriddeExm2() {
		System.out.println("I am methodOverriddeExm2");
	}
	
	public void superKeywardExm() {
		//System.out.println("I am superKeywardExm");
		super.superKeywardExm();
	}
	
	

}
